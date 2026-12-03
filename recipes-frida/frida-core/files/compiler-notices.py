# SPDX-License-Identifier: MIT

import json
import sys
import tarfile
import zipfile
from pathlib import Path, PurePosixPath


def is_notice(name):
    return (
        PurePosixPath(name)
        .name.lower()
        .startswith(("license", "licence", "copying", "notice", "copyright", "patents"))
    )


def write_notice(output, name, contents):
    output.write(f"\n--- {name} ---\n\n".encode())
    output.write(contents)
    output.write(b"\n")


def write_npm_notices(output, archive, mit):
    with tarfile.open(archive, "r:gz") as source:
        files = sorted(member.name for member in source.getmembers() if member.isfile())
        [manifest] = [
            name
            for name in files
            if name.count("/") == 1 and name.endswith("/package.json")
        ]
        package_json = source.extractfile(manifest).read()
        package = json.loads(package_json)
        release = f"{package['name']}@{package['version']}"
        notices = [name for name in files if is_notice(name)]
        if not notices:
            if (
                release not in {"@frida/crypto@1.1.0", "undici-types@5.26.5"}
                or package.get("license") != "MIT"
            ):
                raise ValueError(f"{release}: missing license text")
            write_notice(output, f"npm {release} / upstream package.json", package_json)
            write_notice(
                output,
                f"npm {release} / standard MIT text (npm archive provides no license file)",
                mit,
            )
        for name in notices:
            write_notice(
                output,
                f"npm {release} / {name.split('/', 1)[-1]}",
                source.extractfile(name).read(),
            )


def main(go_cache, npm_cache, go_root, mit_license, destination):
    go_archives = sorted((go_cache / "cache/download").rglob("*.zip"))
    npm_archives = sorted(npm_cache.glob("*.tgz"))
    if not go_archives or not npm_archives:
        raise ValueError("Missing pinned Frida compiler Go or npm archives")
    mit = mit_license.read_bytes()
    destination.parent.mkdir(parents=True, exist_ok=True)
    with destination.open("wb") as output:
        output.write(b"Notices from the Frida compiler build inputs\n")
        toolchain_notices = [go_root / name for name in ("LICENSE", "PATENTS")]
        toolchain_notices.extend(
            path
            for path in sorted((go_root / "src/vendor").rglob("*"))
            if path.is_file() and is_notice(path.name)
        )
        for path in toolchain_notices:
            write_notice(
                output, f"Go toolchain / {path.relative_to(go_root)}", path.read_bytes()
            )
        for archive in go_archives:
            with zipfile.ZipFile(archive) as source:
                notices = sorted(
                    name
                    for name in source.namelist()
                    if not name.endswith("/") and is_notice(name)
                )
                if not notices:
                    raise ValueError(f"{archive.name}: missing Go module license text")
                for name in notices:
                    write_notice(output, f"Go module {name}", source.read(name))
        for archive in npm_archives:
            write_npm_notices(output, archive, mit)


if __name__ == "__main__":
    main(*(Path(value) for value in sys.argv[1:]))
