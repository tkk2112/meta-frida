# SPDX-License-Identifier: MIT

import json
import os
import re
import sys
from pathlib import Path
from xml.etree import ElementTree


def main(root):
    project = root / "luma"
    swift = root / "swift"
    pins = json.loads((project / "Package.resolved").read_text())["pins"]
    pins += json.loads(next((project / "Luma.xcodeproj").rglob("Package.resolved")).read_text())["pins"]
    sources = {entry["location"].lower().removesuffix(".git"): entry["identity"] for entry in pins}
    packages = [project, *(swift / name for name in sorted(set(sources.values())))]
    dependency = re.compile(r'\.package\(\s*url:\s*"([^"]+)"\s*,\s*(?:[^()]|\([^()]*\))*\)')

    for package in packages:
        for manifest in package.glob("Package*.swift"):
            def local(match):
                url = match[1].lower().removesuffix(".git")
                if url not in sources:
                    raise ValueError(f"{manifest}: dependency is missing from the lockfile: {url}")
                path = os.path.relpath(swift / sources[url], package)
                return f'.package(path: "{path}")'

            text = manifest.read_text()
            if package.name == "grdb.swift":
                text = re.sub(r'if ProcessInfo[^\n]+\["SPI_BUILDER"\][^\n]+\{\n[^\n]+swift-docc-plugin[^\n]+\n\}\n', "", text)
            lines = [line if line.lstrip().startswith("//") else dependency.sub(local, line)
                     for line in text.splitlines(keepends=True)]
            manifest.write_text("".join(lines))
        for lock in package.glob("Package.resolved"):
            lock.unlink()

    bindings = project / "Package.swift"
    text = bindings.read_text()
    start = text.index("let fridaSwift: Package.Dependency =")
    finish = text.index("\nlet package", start)
    bindings.write_text(text[:start] +
                        'let fridaSwift: Package.Dependency = .package(path: "../swift/frida-swift")\n' +
                        text[finish:])

    for identity, framework in (("sparkle", "Sparkle"), ("swiftypharo", "PharoVM")):
        package = swift / identity
        candidates = list((package / "vendor").rglob(framework + ".xcframework"))
        if len(candidates) != 1:
            raise ValueError(f"{identity}: expected one staged {framework}.xcframework")
        path = candidates[0].relative_to(package)
        manifest = package / "Package.swift"
        text = manifest.read_text()
        if identity == "swiftypharo":
            start, end = text.index("let localVMRoot"), text.index("let package")
            local = f'let pharoVMTarget: Target = .binaryTarget(name: "PharoVM", path: "{path}")\n\n'
            text = text[:start] + local + text[end:]
        else:
            start = text.index("        .binaryTarget(")
            end = text.index("\n        )", start) + len("\n        )")
            text = text[:start] + f'        .binaryTarget(name: "Sparkle", path: "{path}")' + text[end:]
        manifest.write_text(text)

    xcode = project / "Luma.xcodeproj"
    pbx = xcode / "project.pbxproj"
    text = pbx.read_text()
    local_references = []
    for name in ("frida-swift", "SwiftyR2", "Sparkle"):
        label = f'XCRemoteSwiftPackageReference "{name}"'
        pattern = rf'(?m)^\t\t([A-F0-9]+) /\* {re.escape(label)} \*/ = \{{\n.*?^\t\t\}};\n'
        match = re.search(pattern, text, re.S)
        if not match:
            raise ValueError(f"missing Xcode package reference: {name}")
        local_label = label.replace("XCRemote", "XCLocal")
        local_references.append(
            f'\t\t{match[1]} /* {local_label} */ = {{\n'
            '\t\t\tisa = XCLocalSwiftPackageReference;\n'
            f'\t\t\trelativePath = "../swift/{name.lower()}";\n'
            '\t\t};\n')
        text = text[:match.start()] + text[match.end():]
        text = text.replace(label, local_label)
    marker = "/* End XCLocalSwiftPackageReference section */"
    pbx.write_text(text.replace(marker, "".join(local_references) + marker, 1))
    if "repositoryURL =" in pbx.read_text():
        raise ValueError("unresolved Xcode package reference")
    for lock in xcode.rglob("Package.resolved"):
        lock.unlink()

    scheme = xcode / "xcshareddata/xcschemes/Luma.xcscheme"
    xml = ElementTree.parse(scheme)
    build = xml.getroot().find("BuildAction")
    preactions = build.find("PreActions")
    action = preactions.find("ExecutionAction")
    if action.find("ActionContent").get("title") != "Generate sources":
        raise ValueError("unexpected Luma Xcode pre-action")
    preactions.remove(action)
    xml.write(scheme, encoding="utf-8", xml_declaration=True)

    compiler = project / "Sources/LumaBundleCompiler/main.swift"
    text = compiler.read_text()
    start = text.index("                func installWithNPM() throws {")
    end = text.index("\n                let stagingLockfile", start)
    compiler.write_text(text[:start] + """                guard fm.fileExists(atPath: stagingDir + "/node_modules") else {
                    throw ToolError.buildFailed("Missing SDK-staged npm dependencies.")
                }
""" + text[end:])

    generator = project / "Scripts/generate-sources.sh"
    text = generator.read_text()
    if text.count('"$root/Scripts/stage-pharo-image.sh"') != 1:
        raise ValueError("unexpected Pharo staging command")
    generator.write_text(text.replace('"$root/Scripts/stage-pharo-image.sh"',
                                      'test -s "$pharo_image"', 1))


if __name__ == "__main__":
    main(Path(sys.argv[1]).resolve())
