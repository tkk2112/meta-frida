# SPDX-License-Identifier: MIT

SUMMARY = "Frida Core SDK-host API smoke test"
DESCRIPTION = "Verifies that SDK-host applications can compile and link against the Frida Core C API."

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

DEPENDS = "frida-core"
DEPENDS:append:class-nativesdk:linux = " patchelf-native"

PV = "1.0"

SRC_URI = "\
    file://meson.build \
    file://main.c \
"

S = "${UNPACKDIR}"

inherit meson frida_sdk

require conf/include/frida-darwin-rpath.inc

LDFLAGS:append:class-nativesdk = " -Wl,-rpath-link,${STAGING_LIBDIR}/frida/lib"

LDFLAGS:remove:class-nativesdk:darwin21 = "-Wl,-rpath-link,${STAGING_LIBDIR}/frida/lib"
LDFLAGS:append:class-nativesdk:darwin21 = " -Wl,-rpath,@executable_path/../lib/frida/lib"

RDEPENDS:${PN}:append:class-nativesdk:linux = " nativesdk-frida-glib"

do_install:append:class-nativesdk:darwin21() {
    frida_darwin_strip_build_rpath "${D}${bindir}/frida-core-host-smoketest"
}

do_install:append:class-nativesdk:linux() {
    "${STAGING_BINDIR_NATIVE}/patchelf" --set-rpath '$ORIGIN/../lib/frida/lib' \
        "${D}${bindir}/frida-core-host-smoketest"
}

BBCLASSEXTEND = "nativesdk"
