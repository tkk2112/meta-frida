# SPDX-License-Identifier: MIT

SUMMARY = "Frida's private GLib"
DESCRIPTION = "Frida-patched GLib built as a private static dependency."
HOMEPAGE = "https://github.com/frida/glib"

LICENSE = "LGPL-2.1-or-later"
LIC_FILES_CHKSUM = "file://COPYING;md5=41890f71f740302b785c27661123bff5"

DEPENDS += "\
    frida-libffi \
    frida-pcre2 \
    frida-zlib \
"
DEPENDS:append:class-nativesdk:darwin21 = " nativesdk-gettext"

PV = "${@d.getVarFlag('FRIDA_DEP_VERSION', 'glib')}+git"

inherit frida_dep_meson

# nooelint: oelint.var.override - The additional GVDB source requires named SRC_URI entries
SRC_URI = "\
    ${FRIDA_SOURCE_URI};name=glib \
    ${FRIDA_GLIB_GVDB_URI};name=gvdb;destsuffix=${BP}/subprojects/gvdb \
"

# nooelint: oelint.file.patchsignedoff - DCO sign-off requires the contributor’s attestation
SRC_URI:append:class-nativesdk = " file://0001-gio-drain-shared-task-pool-before-GLib-shutdown.patch"

SRCREV_glib = "${FRIDA_SOURCE_SRCREV}"
SRCREV_gvdb = "${FRIDA_GLIB_GVDB_SRCREV}"
SRCREV_FORMAT = "glib_gvdb"

PKG_CONFIG_PATH:prepend = "${STAGING_LIBDIR}/frida/lib/pkgconfig:"

EXTRA_OEMESON:append = " \
    -Dintrospection=disabled \
    --libexecdir=libexec \
"
# SDK host: Frida Core and language bindings must use one GLib instance.
EXTRA_OEMESON:remove:class-nativesdk = "-Ddefault_library=static"
EXTRA_OEMESON:append:class-nativesdk = " -Ddefault_library=shared"

# Gum installs a GLib allocator that system vasprintf does not use.
EXTRA_OEMESON:append:class-nativesdk:darwin21 = " -Dprintf=internal"

do_configure:prepend() {
    for dependency in libffi libpcre2-8 zlib; do
        resolved="$(
            PKG_CONFIG_PATH="${STAGING_LIBDIR}/frida/lib/pkgconfig" \
            pkg-config --variable=prefix "$dependency"
        )"

        test "$resolved" = "${FRIDA_DEPS_PREFIX}" || \
            bbfatal "$dependency resolved to unexpected prefix: $resolved"
    done
}

FRIDA_GLIB_LIBRARY_SUFFIX = "a"
FRIDA_GLIB_LIBRARY_SUFFIX:class-nativesdk = "so"
FRIDA_GLIB_LIBRARY_SUFFIX:class-nativesdk:darwin21 = "dylib"

do_install:append() {
    for name in \
        glib-2.0 \
        gobject-2.0 \
        gio-2.0 \
        gmodule-2.0 \
        gthread-2.0
    do
        library="lib${name}.${FRIDA_GLIB_LIBRARY_SUFFIX}"

        test -f "${D}${FRIDA_DEPS_PREFIX}/lib/$library" || \
            bbfatal "Missing private GLib library: $library"
    done

    test -f "${D}${FRIDA_DEPS_PREFIX}/include/glib-2.0/glib.h" || \
        bbfatal "Private GLib headers were not installed"

    if find "${D}${libdir}" -maxdepth 1 \
        \( -name 'libglib-2.0*' -o \
           -name 'libgobject-2.0*' -o \
           -name 'libgio-2.0*' \) \
        -print -quit | grep -q .; then
        bbfatal "frida-glib installed a public library"
    fi
}

FILES:${PN}:append = " \
    ${FRIDA_DEPS_PREFIX}/lib/gio \
"

FILES:${PN}-dev:append = " \
    ${FRIDA_DEPS_PREFIX}/bin \
    ${FRIDA_DEPS_PREFIX}/include \
    ${FRIDA_DEPS_PREFIX}/lib/*.so \
    ${FRIDA_DEPS_PREFIX}/lib/glib-2.0 \
    ${FRIDA_DEPS_PREFIX}/lib/pkgconfig \
    ${FRIDA_DEPS_PREFIX}/libexec \
    ${FRIDA_DEPS_PREFIX}/share \
"

FILES:${PN}-staticdev:append = " \
    ${FRIDA_DEPS_PREFIX}/lib/*.a \
"

FILES:${PN}:append:class-nativesdk = " \
    ${FRIDA_DEPS_PREFIX}/lib/*.so.* \
"

FILES:${PN}-dev:append:class-nativesdk:darwin21 = " \
    ${FRIDA_DEPS_PREFIX}/lib/*-2.0.dylib \
"

FILES:${PN}:append:class-nativesdk:darwin21 = " \
    ${FRIDA_DEPS_PREFIX}/lib/*.0.dylib \
"

# The SDK can also contain the public GLib used by GTK.
# nooelint: oelint.vars.mispell.unknown - OpenEmbedded uses PRIVATE_LIBS during packaging.
PRIVATE_LIBS:${PN}:append:class-nativesdk:linux = " \
    libgio-2.0.so.0 \
    libgirepository-2.0.so.0 \
    libglib-2.0.so.0 \
    libgmodule-2.0.so.0 \
    libgobject-2.0.so.0 \
    libgthread-2.0.so.0 \
"
