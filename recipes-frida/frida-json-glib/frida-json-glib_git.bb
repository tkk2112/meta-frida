# SPDX-License-Identifier: MIT

SUMMARY = "Frida's private JSON-GLib"
DESCRIPTION = "Frida-pinned JSON-GLib built as a private dependency."
HOMEPAGE = "https://github.com/frida/json-glib"

LICENSE = "LGPL-2.1-or-later"
LIC_FILES_CHKSUM = "file://COPYING;md5=41890f71f740302b785c27661123bff5"

DEPENDS = "frida-glib"
DEPENDS:append:class-nativesdk:linux = " patchelf-native"
DEPENDS:append:class-nativesdk:darwin21 = " glib-2.0-native"

PV = "${@d.getVarFlag('FRIDA_DEP_VERSION', 'json-glib')}+git"

inherit frida_dep_meson

require conf/include/frida-darwin-rpath.inc

PKG_CONFIG_PATH:prepend = "${STAGING_LIBDIR}/frida/lib/pkgconfig:"

LDFLAGS:append:class-nativesdk:darwin21 = " ${@'-Wl,-rpath,@loader_path' if d.getVar('FRIDA_MESON_LIBRARY') == 'shared' else ''}"

FILES:${PN} += "\
    ${FRIDA_DEPS_PREFIX}/bin \
"
FILES:${PN}:append:class-nativesdk:darwin21 = " ${FRIDA_DEPS_PREFIX}/lib/libjson-glib-1.0.*.dylib"

FILES:${PN}-dev += "\
    ${FRIDA_DEPS_PREFIX}/include \
    ${FRIDA_DEPS_PREFIX}/lib/pkgconfig \
"
FILES:${PN}-dev:append:class-nativesdk:darwin21 = " ${FRIDA_DEPS_PREFIX}/lib/libjson-glib-1.0.dylib"

FILES:${PN}-staticdev += "\
    ${FRIDA_DEPS_PREFIX}/lib/*.a \
"

RDEPENDS:${PN}:append:class-nativesdk:linux = " nativesdk-frida-glib"

do_configure:prepend() {
    for dependency in glib-2.0 gobject-2.0 gio-2.0; do
        resolved="$(
            PKG_CONFIG_PATH="${STAGING_LIBDIR}/frida/lib/pkgconfig" \
            pkg-config --variable=prefix "$dependency"
        )"

        test "$resolved" = "${FRIDA_DEPS_PREFIX}" || \
            bbfatal "$dependency resolved to unexpected prefix: $resolved"
    done
}

do_install:append() {
    library="libjson-glib-1.0.a"
    if [ "${FRIDA_MESON_LIBRARY}" = "shared" ]; then
        library="libjson-glib-1.0.dylib"
    fi

    test -f "${D}${FRIDA_DEPS_PREFIX}/lib/$library" || \
        bbfatal "Private JSON-GLib library $library was not installed"

    test -f "${D}${FRIDA_DEPS_PREFIX}/include/json-glib-1.0/json-glib/json-glib.h" || \
        bbfatal "Private JSON-GLib headers were not installed"

    test -f "${D}${FRIDA_DEPS_PREFIX}/lib/pkgconfig/json-glib-1.0.pc" || \
        bbfatal "Private JSON-GLib pkg-config metadata was not installed"

    if find "${D}${libdir}" -maxdepth 1 \
        \( -name 'libjson-glib-1.0.so' -o \
           -name 'libjson-glib-1.0.so.*' -o \
           -name 'libjson-glib-1.0.a' \) \
        -print -quit | grep -q .; then
        bbfatal "frida-json-glib installed a public library"
    fi
}

do_install:append:class-nativesdk:darwin21() {
    if [ "${FRIDA_MESON_LIBRARY}" = "shared" ]; then
        for binary in "${D}${FRIDA_DEPS_PREFIX}/lib/"libjson-glib-1.0.*.dylib \
                      "${D}${FRIDA_DEPS_PREFIX}/bin/"json-glib-*; do
            frida_darwin_strip_build_rpath "$binary"
        done
    fi
}

do_install:append:class-nativesdk:linux() {
    for binary in "${D}${FRIDA_DEPS_PREFIX}/bin/"json-glib-*; do
        "${STAGING_BINDIR_NATIVE}/patchelf" --set-rpath '$ORIGIN/../lib' "$binary"
    done
}
