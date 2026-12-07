# SPDX-License-Identifier: MIT

SUMMARY = "Swift build toolchain from the official Linux ARM64 release"
DESCRIPTION = "Official ARM64 Swift compiler and build tools staged for BitBake build tasks."
HOMEPAGE = "https://swift.org/"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://usr/share/swift/LICENSE.txt;md5=f6c482a0548ea60d6c2e015776534035"

inherit_defer native

COMPATIBLE_HOST = "aarch64.*-linux$"
INHIBIT_DEFAULT_DEPS = "1"

SRC_URI = "https://download.swift.org/swift-${PV}-release/ubuntu2404-aarch64/swift-${PV}-RELEASE/swift-${PV}-RELEASE-ubuntu24.04-aarch64.tar.gz"
SRC_URI[sha256sum] = "fbb48a69ee6b39ba2b232c55bb4c42457e6b7818b4b7ada76cb657c22b0b7ba8"
S = "${UNPACKDIR}/swift-${PV}-RELEASE-ubuntu24.04-aarch64"

do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install() {
    install -d "${D}${libexecdir}/swift-${PV}"
    cp -R --no-preserve=ownership "${S}/usr/"* "${D}${libexecdir}/swift-${PV}/"
}
