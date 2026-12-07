# SPDX-License-Identifier: MIT

SUMMARY = "Luma GTK for Linux SDK hosts"
DESCRIPTION = "GTK interface for inspecting software with Frida from a Linux SDK host."
HOMEPAGE = "https://luma.frida.re/"
LICENSE = "MIT & Apache-2.0 & BSD-2-Clause & BSD-3-Clause & wxWindows"
LIC_FILES_CHKSUM = "\
    file://LICENSE.md;md5=e073c33756a16c8f648699c4f1bc0f92 \
    file://${UNPACKDIR}/swift/frida-swift/COPYING;md5=daefb4ab251d39dd9ee9f663fcb00d09 \
    file://${UNPACKDIR}/swift/gir2swift/LICENSE;md5=37292957e5fb77dc7ce42386ba5676d0 \
    file://${UNPACKDIR}/swift/grdb.swift/LICENSE;md5=0266fa6686a7bcb515ae8f7aa9fa2a4a \
    file://${UNPACKDIR}/swift/swift-argument-parser/LICENSE.txt;md5=f6c482a0548ea60d6c2e015776534035 \
    file://${UNPACKDIR}/swift/swift-asn1/LICENSE.txt;md5=b1e01b26bacfc2232046c90a330332b3 \
    file://${UNPACKDIR}/swift/swift-asn1/NOTICE.txt;md5=9555189dea9f155b6719495e1b12bcb6 \
    file://${UNPACKDIR}/swift/swift-atomics/LICENSE.txt;md5=f6c482a0548ea60d6c2e015776534035 \
    file://${UNPACKDIR}/swift/swift-collections/LICENSE.txt;md5=f6c482a0548ea60d6c2e015776534035 \
    file://${UNPACKDIR}/swift/swift-crypto/LICENSE.txt;md5=3b83ef96387f14655fc854ddc3c6bd57 \
    file://${UNPACKDIR}/swift/swift-crypto/NOTICE.txt;md5=5dd33207ec93705b85a716cdeefa8229 \
    file://${UNPACKDIR}/swift/swift-nio/LICENSE.txt;md5=3b83ef96387f14655fc854ddc3c6bd57 \
    file://${UNPACKDIR}/swift/swift-nio/NOTICE.txt;md5=05280bc605fa75234ea665e23da4eb95 \
    file://${UNPACKDIR}/swift/swift-nio-http2/LICENSE.txt;md5=3b83ef96387f14655fc854ddc3c6bd57 \
    file://${UNPACKDIR}/swift/swift-nio-http2/NOTICE.txt;md5=531c79f778e2e05783483a27c4973390 \
    file://${UNPACKDIR}/swift/swift-protobuf/LICENSE.txt;md5=ef3949021c69198137b35de598b43366 \
    file://${UNPACKDIR}/swift/swift-system/LICENSE.txt;md5=2380e856fbdbc7ccae6bd699d53ec121 \
    file://${UNPACKDIR}/swift/swiftadw/LICENSE;md5=75f2ee728872512fd66069b76642b701 \
    file://${UNPACKDIR}/swift/swiftatk/LICENSE;md5=75f2ee728872512fd66069b76642b701 \
    file://${UNPACKDIR}/swift/swiftcairo/LICENSE;md5=75f2ee728872512fd66069b76642b701 \
    file://${UNPACKDIR}/swift/swiftgdk/LICENSE;md5=37292957e5fb77dc7ce42386ba5676d0 \
    file://${UNPACKDIR}/swift/swiftgdkpixbuf/LICENSE;md5=75f2ee728872512fd66069b76642b701 \
    file://${UNPACKDIR}/swift/swiftgio/LICENSE;md5=75f2ee728872512fd66069b76642b701 \
    file://${UNPACKDIR}/swift/swiftglib/LICENSE;md5=37292957e5fb77dc7ce42386ba5676d0 \
    file://${UNPACKDIR}/swift/swiftgmodule/LICENSE;md5=37292957e5fb77dc7ce42386ba5676d0 \
    file://${UNPACKDIR}/swift/swiftgobject/LICENSE;md5=37292957e5fb77dc7ce42386ba5676d0 \
    file://${UNPACKDIR}/swift/swiftgraphene/LICENSE;md5=f92bb0764c779834250ac81b1287984b \
    file://${UNPACKDIR}/swift/swiftgsk/LICENSE;md5=f92bb0764c779834250ac81b1287984b \
    file://${UNPACKDIR}/swift/swiftgtk/LICENSE;md5=75f2ee728872512fd66069b76642b701 \
    file://${UNPACKDIR}/swift/swiftharfbuzz/LICENSE;md5=f92bb0764c779834250ac81b1287984b \
    file://${UNPACKDIR}/swift/swiftlibxml/LICENSE;md5=37292957e5fb77dc7ce42386ba5676d0 \
    file://${UNPACKDIR}/swift/swiftpango/LICENSE;md5=37292957e5fb77dc7ce42386ba5676d0 \
    file://${UNPACKDIR}/swift/swiftpangocairo/LICENSE;md5=75f2ee728872512fd66069b76642b701 \
    file://${UNPACKDIR}/swift/swiftypharo/LICENSE.md;md5=acb15d9ed92da178661cc181a2d4196e \
    file://${UNPACKDIR}/swift/swiftyr2/LICENSE.md;md5=ae3db68efb37eea446f4ab24dcfdd95f \
    file://${UNPACKDIR}/swift/yams/LICENSE;md5=54909dabb3e0a25f41d007f2f94c1064 \
"

NO_GENERIC_LICENSE[wxWindows] = "${UNPACKDIR}/swift/frida-swift/COPYING"

# nooelint: oelint.vars.dependsclass - Build helpers execute on the build machine.
DEPENDS = "\
    glib-2.0-native \
    nativesdk-curl \
    nativesdk-frida-core \
    nativesdk-gtk4 \
    nativesdk-gtksourceview5 \
    nativesdk-libadwaita \
    nativesdk-libepoxy \
    nativesdk-librsvg \
    nativesdk-libsoup \
    nativesdk-luma-shader-translate \
    nativesdk-pharo-vm \
    nativesdk-radare2 \
    nativesdk-sqlite3 \
    nativesdk-swift-runtime \
    nativesdk-xz \
    nativesdk-zlib \
    nativesdk-zstd \
    patchelf-native \
    swift-binary-native \
"

SRC_URI = "\
    git://github.com/frida/frida-swift;protocol=https;nobranch=1;name=frida-swift;destsuffix=swift/frida-swift \
    git://github.com/frida-forks/gir2swift.git;protocol=https;nobranch=1;name=gir2swift;destsuffix=swift/gir2swift \
    git://github.com/groue/GRDB.swift;protocol=https;nobranch=1;name=grdb.swift;destsuffix=swift/grdb.swift \
    git://github.com/apple/swift-argument-parser;protocol=https;nobranch=1;name=swift-argument-parser;destsuffix=swift/swift-argument-parser \
    git://github.com/apple/swift-asn1.git;protocol=https;nobranch=1;name=swift-asn1;destsuffix=swift/swift-asn1 \
    git://github.com/apple/swift-atomics.git;protocol=https;nobranch=1;name=swift-atomics;destsuffix=swift/swift-atomics \
    git://github.com/apple/swift-collections.git;protocol=https;nobranch=1;name=swift-collections;destsuffix=swift/swift-collections \
    git://github.com/apple/swift-crypto;protocol=https;nobranch=1;name=swift-crypto;destsuffix=swift/swift-crypto \
    git://github.com/apple/swift-nio.git;protocol=https;nobranch=1;name=swift-nio;destsuffix=swift/swift-nio \
    git://github.com/apple/swift-nio-http2.git;protocol=https;nobranch=1;name=swift-nio-http2;destsuffix=swift/swift-nio-http2 \
    git://github.com/apple/swift-protobuf;protocol=https;nobranch=1;name=swift-protobuf;destsuffix=swift/swift-protobuf \
    git://github.com/apple/swift-system.git;protocol=https;nobranch=1;name=swift-system;destsuffix=swift/swift-system \
    git://github.com/frida-forks/SwiftAdw.git;protocol=https;nobranch=1;name=swiftadw;destsuffix=swift/swiftadw \
    git://github.com/frida-forks/SwiftAtk.git;protocol=https;nobranch=1;name=swiftatk;destsuffix=swift/swiftatk \
    git://github.com/frida-forks/SwiftCairo.git;protocol=https;nobranch=1;name=swiftcairo;destsuffix=swift/swiftcairo \
    git://github.com/frida-forks/SwiftGdk.git;protocol=https;nobranch=1;name=swiftgdk;destsuffix=swift/swiftgdk \
    git://github.com/frida-forks/SwiftGdkPixbuf.git;protocol=https;nobranch=1;name=swiftgdkpixbuf;destsuffix=swift/swiftgdkpixbuf \
    git://github.com/frida-forks/SwiftGIO.git;protocol=https;nobranch=1;name=swiftgio;destsuffix=swift/swiftgio \
    git://github.com/frida-forks/SwiftGLib.git;protocol=https;nobranch=1;name=swiftglib;destsuffix=swift/swiftglib \
    git://github.com/frida-forks/SwiftGModule.git;protocol=https;nobranch=1;name=swiftgmodule;destsuffix=swift/swiftgmodule \
    git://github.com/frida-forks/SwiftGObject.git;protocol=https;nobranch=1;name=swiftgobject;destsuffix=swift/swiftgobject \
    git://github.com/frida-forks/SwiftGraphene.git;protocol=https;nobranch=1;name=swiftgraphene;destsuffix=swift/swiftgraphene \
    git://github.com/frida-forks/SwiftGsk.git;protocol=https;nobranch=1;name=swiftgsk;destsuffix=swift/swiftgsk \
    git://github.com/frida-forks/SwiftGtk.git;protocol=https;nobranch=1;name=swiftgtk;destsuffix=swift/swiftgtk \
    git://github.com/frida-forks/SwiftGtkSourceView.git;protocol=https;nobranch=1;name=swiftgtksourceview;destsuffix=swift/swiftgtksourceview \
    git://github.com/frida-forks/SwiftHarfBuzz.git;protocol=https;nobranch=1;name=swiftharfbuzz;destsuffix=swift/swiftharfbuzz \
    git://github.com/frida-forks/SwiftLibXML.git;protocol=https;nobranch=1;name=swiftlibxml;destsuffix=swift/swiftlibxml \
    git://github.com/frida-forks/SwiftPango.git;protocol=https;nobranch=1;name=swiftpango;destsuffix=swift/swiftpango \
    git://github.com/frida-forks/SwiftPangoCairo.git;protocol=https;nobranch=1;name=swiftpangocairo;destsuffix=swift/swiftpangocairo \
    git://github.com/frida/SwiftyPharo;protocol=https;nobranch=1;name=swiftypharo;destsuffix=swift/swiftypharo \
    git://github.com/radareorg/SwiftyR2;protocol=https;nobranch=1;name=swiftyr2;destsuffix=swift/swiftyr2 \
    git://github.com/jpsim/Yams.git;protocol=https;nobranch=1;name=yams;destsuffix=swift/yams \
    git://github.com/frida/luma.git;protocol=https;nobranch=1;name=luma;destsuffix=luma \
"
SRCREV_frida-swift = "e577f59cf81f42bc6e0d47b804c683708de88a05"
SRCREV_gir2swift = "eb945165d60b94dfcf1cc73d762807cbd5fb3654"
SRCREV_grdb.swift = "b83108d10f42680d78f23fe4d4d80fc88dab3212"
SRCREV_swift-argument-parser = "6a52f3251125d74daf04fcbd5e6f08a75d074382"
SRCREV_swift-asn1 = "d9a5b37470adc940d22c3bcd5ca6953a516b727f"
SRCREV_swift-atomics = "0442cb5a3f98ab802acb777929fdb446bda11a34"
SRCREV_swift-collections = "a0cb0954ecb21e4e31b0070e6ed5674e8556685a"
SRCREV_swift-crypto = "95ba0316a9b733e92bb6b071255ff46263bbe7dc"
SRCREV_swift-nio = "a931f2c1de8dd49381ce3bf2e279d033f68d8865"
SRCREV_swift-nio-http2 = "0f3e54e29c944c2e835ad52159da7d9e1c94ac69"
SRCREV_swift-protobuf = "55d7a1cc5666b85c13464aea1c4b4a90feccb4c8"
SRCREV_swift-system = "869129b7bf4ecc57b97d0193ad29690ca2134750"
SRCREV_swiftadw = "fc1528abda59e983ce4d1120a73af95892389cc2"
SRCREV_swiftatk = "c00c0ad22b54fc07660974fcc1711b7a565e4677"
SRCREV_swiftcairo = "169e307dddce627a02d69738cdee1e31fe0335bc"
SRCREV_swiftgdk = "7157230316f787818b4c2343e887513963380250"
SRCREV_swiftgdkpixbuf = "4fe568a42a4abc571874b3baf379ef8d9012b4cf"
SRCREV_swiftgio = "742c930389e7812f50345addb94f0c82e16ebc13"
SRCREV_swiftglib = "a70d5881d644eee1c9a51c03a46fc693221a371b"
SRCREV_swiftgmodule = "b7f4ea041b4589a366c7dc19def8772fc56037af"
SRCREV_swiftgobject = "9d8e88bafb2fd2a7a24c5e4cacebdaca7abf811b"
SRCREV_swiftgraphene = "d5a1cbb0bcf809901380e91edaf0576ccec2542f"
SRCREV_swiftgsk = "7f135f80cab144652ffca96094200784b79b91f4"
SRCREV_swiftgtk = "664f8d323aa3df7fb1c76249ff467e5898bf8d2c"
SRCREV_swiftgtksourceview = "804c3c121523d8812cfaf4b0fe37960738fb1397"
SRCREV_swiftharfbuzz = "9c4b601908326e0757a2e0bc6019d4cd0ba59c28"
SRCREV_swiftlibxml = "bf42585f43b95e2e9a2d7b0957c1697e2f54b332"
SRCREV_swiftpango = "1ac3a34558780512d4979de16f21e3847ac8c2dd"
SRCREV_swiftpangocairo = "6034b1080df9a5626b3910d6acab69793768e447"
SRCREV_swiftypharo = "ceb0cbc45073b17f37f63cf7ceee9f1d347c481d"
SRCREV_swiftyr2 = "61d858433b315ce25b3ab8429b917fb1266d13a9"
SRCREV_yams = "9ff1cc9327586db4e0c8f46f064b6a82ec1566fa"
SRCREV_luma = "4712b69a4d3d59c385ab80f4a3b4cac1ccc2b1a6"
SRCREV_FORMAT = "frida-swift_gir2swift_grdb.swift_swift-argument-parser_swift-asn1_swift-atomics_swift-collections_swift-crypto_swift-nio_swift-nio-http2_swift-protobuf_swift-system_swiftadw_swiftatk_swiftcairo_swiftgdk_swiftgdkpixbuf_swiftgio_swiftglib_swiftgmodule_swiftgobject_swiftgraphene_swiftgsk_swiftgtk_swiftgtksourceview_swiftharfbuzz_swiftlibxml_swiftpango_swiftpangocairo_swiftypharo_swiftyr2_yams_luma"

COMPATIBLE_HOST = "aarch64.*-linux$"
S = "${UNPACKDIR}/luma"
B = "${WORKDIR}/build"

inherit pkgconfig python3native

python do_configure() {
    import json
    import os
    import re
    import subprocess
    from pathlib import Path

    root = Path(d.getVar("UNPACKDIR"))
    app = root / "luma"
    gtk = app / "LumaGtk"
    # SwiftPM can remove Package.resolved after all dependencies become local.
    lock = subprocess.check_output(["git", "show", "HEAD:LumaGtk/Package.resolved"], cwd=app)
    pins = json.loads(lock)["pins"]
    names = {pin["location"].lower().removesuffix(".git"): pin["identity"] for pin in pins}
    packages = [app, gtk] + [root / "swift" / name for name in names.values()]
    remote = re.compile(r'\.package\(\s*url:\s*"([^"]+)"\s*,\s*(?:[^()]|\([^()]*\))*\)')
    local = re.compile(r'\.package\(\s*(?:name:\s*"[^"]+"\s*,\s*)?path:\s*"([^"]+)"\s*\)')
    count = 0
    for package in packages:
        for manifest in package.glob("Package*.swift"):
            source = manifest.read_text()
            if package.name == "gir2swift":
                source, removed = re.subn(
                    r'#if compiler\(>=6\.2\)\npackageDependencies\.append\(\n[^\n]+swift-docc-static[^\n]+\n\)\n#endif\n',
                    '', source)
                if removed != 1 and "swift-docc-static" in source:
                    bb.fatal("Unexpected gir2swift DocC dependency block")
            if package.name == "swiftlibxml":
                source, removed = re.subn(
                    r'#if compiler\(>=6\.2\)\nlet packageDependencies: \[Package\.Dependency\] = \[\n[^\n]+swift-docc-static[^\n]+\n\]\n#else\n(.*?)#endif\n',
                    r'\1', source, flags=re.S)
                if removed != 1 and "swift-docc-static" in source:
                    bb.fatal("Unexpected SwiftLibXML DocC dependency block")
            if package.name == "grdb.swift":
                source = re.sub(r'if ProcessInfo[^\n]+\["SPI_BUILDER"\][^\n]+\{\n[^\n]+swift-docc-plugin[^\n]+\n\}\n', "", source)
            source = re.sub(r'(?m)^\s*\.package\(url: "[^"]+/swift-docc-plugin",[^\n]+\n', '', source)

            def replace(match):
                key = match[1].lower().removesuffix(".git")
                if key not in names:
                    bb.fatal(f"{manifest}: remote dependency absent from the lock: {key}")
                path = os.path.relpath(root / "swift" / names[key], package)
                return f'.package(path: "{path}")'

            lines = source.splitlines(keepends=True)
            checked = "".join(line if line.lstrip().startswith("//") else remote.sub(replace, line) for line in lines)
            # Resolve multiline declarations such as the Frida Swift fallback.
            checked = remote.sub(replace, re.sub(r'(?m)^\s*//[^\n]*\.package\(url:[^\n]*\n', '', checked))
            for path in local.findall(checked):
                if not (package / path / "Package.swift").is_file():
                    bb.fatal(f"{manifest}: local package does not exist: {path}")
                count += 1
            manifest.write_text(checked)
    bb.note(f"Verified {count} Linux Swift package paths against {len(pins)} locked source revisions")
}

do_resolve() {
    sed -i \
        -e 's/^                "SwiftLibXML",/                .product(name: "SwiftLibXML", package: "swiftlibxml"),/' \
        -e 's/^                "Yams"$/                .product(name: "Yams", package: "yams")/' \
        "${UNPACKDIR}/swift/gir2swift/Package.swift"
}
addtask resolve after do_configure

LUMA_GIR_ARCHIVE = "luma-gtk-gir-${MACHINE}.tar.gz"
do_compile[depends] += "luma-gtk-gir:do_deploy"

require luma-gtk-compile.inc
require luma-gtk-install.inc

inherit_defer nativesdk
