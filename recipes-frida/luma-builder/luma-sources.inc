# SPDX-License-Identifier: MIT

# nooelint: oelint.file.patchsignedoff - DCO sign-off requires the contributor’s attestation
SRC_URI = "\
    git://github.com/frida/luma.git;protocol=https;nobranch=1;name=luma;destsuffix=luma \
    git://github.com/frida/frida-swift.git;protocol=https;nobranch=1;name=frida-swift;destsuffix=swift/frida-swift \
    git://github.com/groue/GRDB.swift.git;protocol=https;nobranch=1;name=grdb-swift;destsuffix=swift/grdb.swift \
    git://github.com/sparkle-project/Sparkle.git;protocol=https;nobranch=1;name=sparkle;destsuffix=swift/sparkle \
    git://github.com/apple/swift-asn1.git;protocol=https;nobranch=1;name=swift-asn1;destsuffix=swift/swift-asn1 \
    git://github.com/apple/swift-atomics.git;protocol=https;nobranch=1;name=swift-atomics;destsuffix=swift/swift-atomics \
    git://github.com/apple/swift-collections.git;protocol=https;nobranch=1;name=swift-collections;destsuffix=swift/swift-collections \
    git://github.com/apple/swift-crypto.git;protocol=https;nobranch=1;name=swift-crypto;destsuffix=swift/swift-crypto \
    git://github.com/apple/swift-nio.git;protocol=https;nobranch=1;name=swift-nio;destsuffix=swift/swift-nio \
    git://github.com/apple/swift-nio-http2.git;protocol=https;nobranch=1;name=swift-nio-http2;destsuffix=swift/swift-nio-http2 \
    git://github.com/apple/swift-protobuf.git;protocol=https;nobranch=1;name=swift-protobuf;destsuffix=swift/swift-protobuf \
    git://github.com/apple/swift-system.git;protocol=https;nobranch=1;name=swift-system;destsuffix=swift/swift-system \
    git://github.com/frida/SwiftyPharo.git;protocol=https;nobranch=1;name=swiftypharo;destsuffix=swift/swiftypharo \
    git://github.com/radareorg/SwiftyR2.git;protocol=https;nobranch=1;name=swiftyr2;destsuffix=swift/swiftyr2 \
    https://registry.npmjs.org/@types/frida-gum/-/frida-gum-19.13.0.tgz;sha256sum=cfa965b5117b1d42d2210e909fa9de65e7e5f90c773493cc64127e5385f90877;downloadfilename=luma-${PV}-types-frida-gum-19.13.0.tgz;subdir=npm;unpack=0 \
    https://registry.npmjs.org/@types/node/-/node-18.19.130.tgz;sha256sum=30e36412dac091a634407127bea2c712c55de136e33c2d234b1529bb876418ca;downloadfilename=luma-${PV}-types-node-18.19.130.tgz;subdir=npm;unpack=0 \
    https://registry.npmjs.org/frida-fs/-/frida-fs-8.1.2.tgz;sha256sum=de0d7302c1cfacff164ad87818df9258589aed475ad878f4655ec940a5b49722;downloadfilename=luma-${PV}-frida-fs-8.1.2.tgz;subdir=npm;unpack=0 \
    https://registry.npmjs.org/frida-itrace/-/frida-itrace-7.0.0.tgz;sha256sum=a1b6ba5da6880b977ccf61d7f92ebf96c26f6944ff6cf8dd22a08a3dcc3042d8;downloadfilename=luma-${PV}-frida-itrace-7.0.0.tgz;subdir=npm;unpack=0 \
    https://registry.npmjs.org/frida-java-bridge/-/frida-java-bridge-7.1.0.tgz;sha256sum=7538f7c4ec63192041e8423fe3b01b62428e920a1190543482b9f16b63ba110b;downloadfilename=luma-${PV}-frida-java-bridge-7.1.0.tgz;subdir=npm;unpack=0 \
    https://registry.npmjs.org/frida-remote-stream/-/frida-remote-stream-6.0.3.tgz;sha256sum=f885610932b052297c961f6b01665e85d3423daca5989a32ea083ed58cb14ae9;downloadfilename=luma-${PV}-frida-remote-stream-6.0.3.tgz;subdir=npm;unpack=0 \
    https://registry.npmjs.org/frida-swift-bridge/-/frida-swift-bridge-4.0.0-preview.1.tgz;sha256sum=caac4183307ef2982a0d92d639aea1a5ab0fa2830da944788ca370b8fe1eb842;downloadfilename=luma-${PV}-frida-swift-bridge-4.0.0-preview.1.tgz;subdir=npm;unpack=0 \
    https://registry.npmjs.org/tiny-typed-emitter/-/tiny-typed-emitter-2.1.0.tgz;sha256sum=3987c8bf8c418a308d1031d0ac7d0539c7ae9d85a1c383eab449cc8507e6ab3a;downloadfilename=luma-${PV}-tiny-typed-emitter-2.1.0.tgz;subdir=npm;unpack=0 \
    https://registry.npmjs.org/undici-types/-/undici-types-5.26.5.tgz;sha256sum=503bffdea1bee0526fb2ac75a4ac01ee5e712f251fabdeb8da4b408a519ed465;downloadfilename=luma-${PV}-undici-types-5.26.5.tgz;subdir=npm;unpack=0 \
    https://github.com/frida/SwiftyPharo/releases/download/vm-20261126.1/SwiftyPharo.image.zip;sha256sum=3805b244c5dea496d43a9ef243568c53aa65d875de7c512f15ba07a6aa983899;downloadfilename=luma-${PV}-pharo-vm-20261126.1.zip;subdir=pharo \
    file://0001-use-the-staged-radare2-system-library.patch;patchdir=${UNPACKDIR}/swift/swiftyr2 \
    file://0002-use-the-packaged-shader-translator.patch \
    file://0003-import-SQLite3-in-LumaCore-on-macOS.patch \
    file://0004-grdb-use-the-WAL-snapshot-fallback-on-macOS.patch;patchdir=${UNPACKDIR}/swift/grdb.swift \
    file://luma-build \
    file://package-luma.py \
    file://prepare-luma.py \
    file://swift-wrapper \
    https://github.com/frida/SwiftyPharo/releases/download/vm-20261120.1/PharoVM.xcframework.zip;name=pharovm;downloadfilename=luma-${PV}-PharoVM.xcframework.zip;subdir=swift/swiftypharo/vendor \
    https://github.com/sparkle-project/Sparkle/releases/download/2.9.6/Sparkle-for-Swift-Package-Manager.zip;name=sparkleasset;downloadfilename=luma-${PV}-Sparkle.xcframework.zip;subdir=swift/sparkle/vendor \
"
SRC_URI[pharovm.sha256sum] = "0ba722dcc95ff4e1217d19f9660c363b3f19bf307a030925713d9ca3d52f994c"
SRC_URI[sparkleasset.sha256sum] = "8d5fb41d960b43f4a68aa14126bf62b098544ec8d191cdcc73eb14e63a8e7606"

SRCREV_luma = "4712b69a4d3d59c385ab80f4a3b4cac1ccc2b1a6"
SRCREV_frida-swift = "e577f59cf81f42bc6e0d47b804c683708de88a05"
SRCREV_grdb-swift = "b83108d10f42680d78f23fe4d4d80fc88dab3212"
SRCREV_sparkle = "ac2def288cbff5cfc7df3ffef6abdf45b72bcb0a"
SRCREV_swift-asn1 = "d9a5b37470adc940d22c3bcd5ca6953a516b727f"
SRCREV_swift-atomics = "0442cb5a3f98ab802acb777929fdb446bda11a34"
SRCREV_swift-collections = "a0cb0954ecb21e4e31b0070e6ed5674e8556685a"
SRCREV_swift-crypto = "95ba0316a9b733e92bb6b071255ff46263bbe7dc"
SRCREV_swift-nio = "a931f2c1de8dd49381ce3bf2e279d033f68d8865"
SRCREV_swift-nio-http2 = "0f3e54e29c944c2e835ad52159da7d9e1c94ac69"
SRCREV_swift-protobuf = "55d7a1cc5666b85c13464aea1c4b4a90feccb4c8"
SRCREV_swift-system = "869129b7bf4ecc57b97d0193ad29690ca2134750"
SRCREV_swiftypharo = "ceb0cbc45073b17f37f63cf7ceee9f1d347c481d"
SRCREV_swiftyr2 = "61d858433b315ce25b3ab8429b917fb1266d13a9"
SRCREV_FORMAT = "luma_frida-swift_grdb-swift_sparkle_swift-asn1_swift-atomics_swift-collections_swift-crypto_swift-nio_swift-nio-http2_swift-protobuf_swift-system_swiftypharo_swiftyr2"
