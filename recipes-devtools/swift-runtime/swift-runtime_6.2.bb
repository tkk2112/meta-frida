# SPDX-License-Identifier: MIT

SUMMARY = "Swift 6.2 ARM64 Linux libraries and development modules"
DESCRIPTION = "Runtime libraries and build modules for Swift programs on ARM64 Linux."
HOMEPAGE = "https://swift.org/"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://usr/share/swift/LICENSE.txt;md5=f6c482a0548ea60d6c2e015776534035"

DEPENDS = "curl zlib"

COMPATIBLE_HOST = "aarch64.*-linux$"

SRC_URI = "https://download.swift.org/swift-${PV}-release/ubuntu2404-aarch64/swift-${PV}-RELEASE/swift-${PV}-RELEASE-ubuntu24.04-aarch64.tar.gz"
SRC_URI[sha256sum] = "fbb48a69ee6b39ba2b232c55bb4c42457e6b7818b4b7ada76cb657c22b0b7ba8"
S = "${UNPACKDIR}/swift-${PV}-RELEASE-ubuntu24.04-aarch64"

do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install() {
    install -d "${D}${libdir}/swift"
    cp -R --no-preserve=ownership "${S}/usr/lib/swift/linux" "${D}${libdir}/swift/"

    # Swift 6.2 FoundationXML requires libxml2.so.2, which Wrynose does not ship.
    rm -rf "${D}${libdir}/swift/linux/FoundationXML.swiftmodule"
    rm -f "${D}${libdir}/swift/linux/libFoundationXML.so"
}

FILES:${PN} += "${libdir}/swift/linux/*.so*"
FILES:${PN}-dev += "\
    ${libdir}/swift/linux/aarch64 \
    ${libdir}/swift/linux/*.h \
    ${libdir}/swift/linux/*.modulemap \
    ${libdir}/swift/linux/*.swiftmodule \
    ${libdir}/swift/linux/*.swiftcrossimport \
"
FILES:${PN}-staticdev += "${libdir}/swift/linux/*.a"

BBCLASSEXTEND = "nativesdk"
