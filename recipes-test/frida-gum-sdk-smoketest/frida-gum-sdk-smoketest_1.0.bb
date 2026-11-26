SUMMARY = "Frida Gum macOS SDK link and runtime smoke test"
DESCRIPTION = "Minimal consumer of the packaged Frida Gum SDK"
LICENSE = "CLOSED"

DEPENDS = "\
    frida-gum \
"

SRC_URI = "\
    file://meson.build \
    file://main.c \
"

S = "${UNPACKDIR}"

PKG_CONFIG_PATH:prepend = "${STAGING_LIBDIR}/frida/lib/pkgconfig:"

inherit meson pkgconfig

COMPATIBLE_HOST = "aarch64.*-darwin21"
BBCLASSEXTEND = "nativesdk"
