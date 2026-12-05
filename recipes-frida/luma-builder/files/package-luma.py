# SPDX-License-Identifier: MIT

import os
from pathlib import Path
import shutil
import subprocess
import sys


LOADS = {
    "LC_LOAD_DYLIB",
    "LC_LOAD_WEAK_DYLIB",
    "LC_REEXPORT_DYLIB",
    "LC_LOAD_UPWARD_DYLIB",
    "LC_LAZY_LOAD_DYLIB",
}


def system_path(name):
    return name.startswith(("/usr/lib/", "/System/Library/"))


def xcode(*args):
    return subprocess.check_output(("/usr/bin/xcrun", "--sdk", "macosx", *args), text=True)


def load_commands(binary):
    command = None
    for line in xcode("otool", "-arch", "arm64", "-l", binary).splitlines():
        field, _, value = line.strip().partition(" ")
        if field == "cmd":
            command = value
        elif field in {"name", "path"} and command in LOADS | {"LC_ID_DYLIB", "LC_RPATH"}:
            yield command, value.rsplit(" (offset ", 1)[0]


def is_macho(path):
    if path.is_symlink() or not path.is_file():
        return False
    with path.open("rb") as stream:
        header = stream.read(8)
        if header[:4] == bytes.fromhex("cffaedfe"):
            return True
        if header[:4] in (bytes.fromhex("cafebabe"), bytes.fromhex("cafebabf")):
            # A Java class file has the same magic as a universal Mach-O.
            count = int.from_bytes(header[4:], "big")
            stride = 20 if header[3] == 0xBE else 32
            return any(
                stream.read(stride)[:4] == bytes.fromhex("0100000c")
                for _ in range(min(count, 32))
            )
    return False


def package(app, sdk):
    frameworks = app / "Contents/Frameworks"
    plugins = app / "Contents/PlugIns"
    executable = app / "Contents/MacOS/Luma"
    library = sdk / "lib"
    search_dirs = (library, library / "frida/lib")
    binaries = {path: path for path in sorted(app.rglob("*")) if is_macho(path)}
    if ("LC_RPATH", "@executable_path/../Frameworks") not in load_commands(executable):
        raise ValueError("Luma must search its embedded Frameworks directory")
    pending = list(binaries)
    copied = []

    def embed(source, destination):
        source = source.resolve(strict=True)
        if not source.is_relative_to(library):
            raise ValueError(f"{source} is outside the SDK library directories")
        if not any(destination.resolve().is_relative_to(directory) for directory in (frameworks, plugins)):
            raise ValueError(f"{destination} is outside the app code directories")
        if destination in binaries:
            if binaries[destination] != source:
                raise ValueError(f"Conflicting sources for {destination.name}")
        else:
            if destination.exists():
                raise ValueError(f"Cannot replace existing bundle file {destination}")
            destination.parent.mkdir(parents=True, exist_ok=True)
            shutil.copyfile(source, destination)
            binaries[destination] = source
            pending.append(destination)
            copied.append(destination)

    plugin = "frida-compiler-backend.dylib"
    embed(library / "frida-1.0/plugins" / plugin, plugins / plugin)
    notice = sdk / "share/licenses/frida-core-compiler/NOTICE"
    resources = app / "Contents/Resources"
    resources.mkdir(parents=True, exist_ok=True)
    shutil.copyfile(notice, resources / "FridaCompiler-NOTICE.txt")

    def dependency(binary, source, name):
        if system_path(name):
            return name
        if name.startswith("@rpath/"):
            relative = name.removeprefix("@rpath/")
            destination = frameworks / relative
            if destination.is_file() and destination.resolve().is_relative_to(frameworks):
                return name
            for directory in search_dirs:
                candidate = directory / relative
                if candidate.is_file():
                    embed(candidate, destination)
                    return name
        elif name.startswith("@loader_path/"):
            relative = name.removeprefix("@loader_path/")
            local = (binary.parent / relative).resolve()
            if local.is_relative_to(app) and local.is_file():
                return name
            candidate = (source.parent / relative).resolve()
            if candidate.is_relative_to(library) and candidate.is_file():
                destination = frameworks / candidate.name
                embed(candidate, destination)
                return "@loader_path/" + os.path.relpath(destination, binary.parent)
        elif name.startswith("@executable_path/"):
            relative = name.removeprefix("@executable_path/")
            local = (executable.parent / relative).resolve()
            if local.is_relative_to(app) and local.is_file():
                return name
        elif Path(name).is_absolute():
            candidate = Path(name).resolve()
            if candidate.is_relative_to(library) and candidate.is_file():
                destination = frameworks / Path(name).name
                embed(candidate, destination)
                return "@rpath/" + destination.name
        raise ValueError(f"{binary.relative_to(app)} has an unresolved library: {name}")

    while pending:
        binary = pending.pop()
        source = binaries[binary]
        changes = []
        for command, name in dict.fromkeys(load_commands(binary)):
            if command == "LC_RPATH":
                if name.startswith("/") and not system_path(name):
                    changes.extend(("-delete_rpath", name))
                elif not system_path(name):
                    kind, _, relative = name.partition("/")
                    roots = {"@loader_path": binary.parent, "@executable_path": executable.parent}
                    if kind not in roots or not (roots[kind] / relative).resolve().is_relative_to(app):
                        raise ValueError(f"{binary.relative_to(app)} has an external runpath: {name}")
            elif command == "LC_ID_DYLIB":
                if name.startswith("/") and not system_path(name):
                    if binary.is_relative_to(frameworks):
                        identity = "@rpath/" + str(binary.relative_to(frameworks))
                    else:
                        identity = "@loader_path/" + binary.name
                    changes.extend(("-id", identity))
            else:
                new_name = dependency(binary, source, name)
                if new_name != name:
                    changes.extend(("-change", name, new_name))
        if changes:
            xcode("install_name_tool", *changes, binary)

    # The enclosing app is signed by the launcher after its frameworks.
    for binary in copied:
        subprocess.run(("/usr/bin/codesign", "--force", "--sign", "-", binary), check=True)
    print(f"Bundled {len(copied)} SDK runtime libraries and plugins", flush=True)


if __name__ == "__main__":
    try:
        package(*(Path(value).resolve(strict=True) for value in sys.argv[1:]))
    except (OSError, ValueError, subprocess.CalledProcessError) as error:
        sys.exit(f"Cannot package Luma.app: {error}")
