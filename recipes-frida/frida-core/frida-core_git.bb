# SPDX-License-Identifier: MIT

SUMMARY = "Frida Core instrumentation framework"
DESCRIPTION = "Frida Core with the Linux local backend and frida-server."
HOMEPAGE = "https://frida.re/"

LICENSE = "wxWindows"
LICENSE:append = "${@bb.utils.contains('PACKAGECONFIG', 'compiler', ' & MIT & Apache-2.0 & BSD-2-Clause & BSD-3-Clause', '', d)}"
LIC_FILES_CHKSUM = "\
    file://COPYING;beginline=1;endline=7;md5=1d5e6a1f76dff6205d5a997bce134d2c \
    file://subprojects/efni/COPYING;md5=daefb4ab251d39dd9ee9f663fcb00d09 \
"
NO_GENERIC_LICENSE[wxWindows] = "COPYING"

DEPENDS = "\
    binutils-native \
    frida-brotli \
    frida-brotli-native \
    frida-capstone \
    frida-glib \
    frida-gum \
    frida-json-glib \
    frida-libbpf \
    frida-libgee \
    frida-libgee-native \
    frida-libsoup \
    frida-vala-native \
    glib-2.0-native \
    python3-native \
"
DEPENDS:append:class-nativesdk = " patchelf-native"
DEPENDS:append:class-nativesdk:darwin21 = " clang-native"
DEPENDS:remove:class-nativesdk:darwin21 = " frida-libbpf patchelf-native"

PV = "${FRIDA_VERSION}+git"

FRIDA_COMPONENT = "frida-core"

inherit frida_meson

require conf/include/frida-darwin-clang.inc

require conf/include/frida-darwin-rpath.inc

require frida-compiler-sources.inc

# nooelint: oelint.var.override - The additional releng sources require named SRC_URI entries
SRC_URI = "\
    ${FRIDA_SOURCE_URI};name=core \
    ${@d.getVarFlag('FRIDA_COMPONENT_URI', 'efni')};name=efni;destsuffix=${BP}/subprojects/efni \
    ${FRIDA_RELENG_URI};name=releng;destsuffix=${BP}/releng \
    ${FRIDA_RELENG_MESON_URI};name=relengmeson;destsuffix=${BP}/releng/meson \
    ${FRIDA_RELENG_TOMLKIT_URI};name=relengtomlkit;destsuffix=${BP}/releng/tomlkit \
    file://frida-core.cross.in \
    file://frida-core.native.in \
    file://frida-valac.in \
"
SRC_URI:append:class-nativesdk = " file://frida-core.nativesdk.cross"
SRC_URI:append = " ${@bb.utils.contains('PACKAGECONFIG', 'compiler', d.getVar('FRIDA_COMPILER_SRC_URI') + ' file://compiler-notices.py', '', d)}"

# nooelint: oelint.file.patchsignedoff - DCO sign-off requires the contributor’s attestation
SRC_URI:append:class-nativesdk:darwin21 = " \
    file://0001-meson-guard-Darwin-payload-build-tools.patch \
    file://0002-look-for-plugins-in-the-macOS-app-bundle.patch \
"

SRCREV_core = "${FRIDA_SOURCE_SRCREV}"
SRCREV_efni = "${@d.getVarFlag('FRIDA_COMPONENT_SRCREV', 'efni')}"
SRCREV_releng = "${FRIDA_RELENG_SRCREV}"
SRCREV_relengmeson = "${FRIDA_RELENG_MESON_SRCREV}"
SRCREV_relengtomlkit = "${FRIDA_RELENG_TOMLKIT_SRCREV}"
SRCREV_FORMAT = "core_efni_releng_relengmeson_relengtomlkit"

PACKAGECONFIG ??= ""
PACKAGECONFIG[compiler] = "-Dcompiler_backend=enabled,-Dcompiler_backend=disabled,go-binary-native"

GO_MOD_CACHE_DIR = "frida-compiler-go"
FRIDA_COMPILER_NOTICE_DIR = "${datadir}/licenses/${BPN}-compiler"

# Core installs into normal system locations, unlike private dependencies.
FRIDA_MESON_PREFIX = "${prefix}"
FRIDA_MESON_BINDIR = "${bindir}"
FRIDA_MESON_LIBDIR = "${libdir}"
FRIDA_MESON_INCLUDEDIR = "${includedir}"
FRIDA_MESON_DATADIR = "${datadir}"

FRIDA_MESON_LIBRARY = "${FRIDA_CORE_LIBRARY}"

FRIDA_VALAC = "${STAGING_LIBDIR_NATIVE}/frida-vala/bin/valac"
FRIDA_VAPIDIR = "${STAGING_LIBDIR_NATIVE}/frida-vala/share/vala-0.58/vapi"
FRIDA_TARGET_VAPIDIR = "${STAGING_LIBDIR}/frida/share/vala/vapi"

PKG_CONFIG_PATH:prepend = "${STAGING_LIBDIR}/frida/lib/pkgconfig:"
export EXTRA_NATIVE_PKGCONFIG_PATH = ":${STAGING_LIBDIR_NATIVE}/frida/lib/pkgconfig"

FRIDA_CORE_SERVER = "enabled"
FRIDA_CORE_SERVER:class-nativesdk = "disabled"

FRIDA_CORE_LIBRARY = "static"
FRIDA_CORE_LIBRARY:class-nativesdk = "shared"

FRIDA_CORE_ASSETS = "embedded"
FRIDA_CORE_ASSETS:class-nativesdk = "installed"

MESON_CROSS_FILE:append = " --cross-file ${B}/frida-core.cross"
MESON_CROSS_FILE:append:class-nativesdk = " --cross-file ${UNPACKDIR}/frida-core.nativesdk.cross"

CFLAGS:remove:class-nativesdk:darwin21 = "-fcanon-prefix-map"
LDFLAGS:append:class-nativesdk:darwin21 = " -Wl,-rpath,@loader_path/frida/lib"
MESON_CROSS_FILE:append:class-nativesdk:darwin21 = " --cross-file ${WORKDIR}/frida-darwin.cross"

# nooelint: oelint.task.heredocs - Render the Darwin compiler and tool locations
do_write_config:append:class-nativesdk() {
    if [ "${SDK_OS}" = "darwin21" ]; then
        cat > "${WORKDIR}/frida-darwin.cross" <<EOF
[binaries]
c = ${@meson_array('FRIDA_DARWIN_CLANG', d)}
objc = ${@meson_array('FRIDA_DARWIN_CLANG', d)}
objcpp = ${@meson_array('FRIDA_DARWIN_CLANG', d)}
otool = '${STAGING_BINDIR_TOOLCHAIN}/${TARGET_PREFIX}otool'
libtool = '${STAGING_BINDIR_TOOLCHAIN}/${TARGET_PREFIX}libtool'
install_name_tool = '${STAGING_BINDIR_TOOLCHAIN}/${TARGET_PREFIX}install_name_tool'
lipo = '${STAGING_BINDIR_TOOLCHAIN}/${TARGET_PREFIX}lipo'

[built-in options]
c_link_args = ${@meson_array('FRIDA_DARWIN_LINK_FLAGS', d)}
objc_link_args = ${@meson_array('FRIDA_DARWIN_LINK_FLAGS', d)}
objcpp_link_args = ${@meson_array('FRIDA_DARWIN_LINK_FLAGS', d)}
EOF
    fi
}

EXTRA_OEMESON:append = "\
    --native-file=${B}/frida-core.native \
    -Dfrida_version=${FRIDA_VERSION} \
    -Dlocal_backend=enabled \
    -Dsocket_backend=enabled \
    -Dsimmy_backend=disabled \
    -Dfruity_backend=disabled \
    -Ddroidy_backend=disabled \
    -Dbarebone_backend=disabled \
    -Dserver=${FRIDA_CORE_SERVER} \
    -Dportal=disabled \
    -Dinject=disabled \
    -Dgadget=disabled \
    -Dtests=disabled \
    -Dconnectivity=disabled \
    -Dmapper=disabled \
    -Dcompat=disabled \
    -Dassets=${FRIDA_CORE_ASSETS} \
"

do_configure:prepend() {
    if ${@bb.utils.contains('PACKAGECONFIG', 'compiler', 'true', 'false', d)}; then
        export GOMODCACHE="${UNPACKDIR}/${GO_MOD_CACHE_DIR}"
        export GOCACHE="${WORKDIR}/frida-compiler-go-cache"
        export CGO_CFLAGS="${CFLAGS}"
        export GOENV=off GOFLAGS="-mod=readonly -modcacherw -trimpath"
        export GOPROXY=off GOSUMDB=off GOTOOLCHAIN=local
        if [ "${SDK_OS}" = "darwin21" ] && [ "${CLASSOVERRIDE}" = "class-nativesdk" ]; then
            export CGO_LDFLAGS="${FRIDA_DARWIN_TOOLCHAIN_LINK_FLAGS}"
        fi
        export npm_config_cache="${WORKDIR}/frida-compiler-npm-cache"
        export npm_config_offline=true npm_config_ignore_scripts=true
        export npm_config_audit=false npm_config_fund=false
        npm cache add "${UNPACKDIR}"/frida-compiler-npm/*.tgz
    fi

    test -x "${FRIDA_VALAC}" || \
        bbfatal "Frida Vala compiler not found"

    test -f "${FRIDA_VAPIDIR}/glib-2.0.vapi" || \
        bbfatal "Frida Vala GLib VAPI not found"

    test -f "${FRIDA_VAPIDIR}/gobject-2.0.vapi" || \
        bbfatal "Frida Vala GObject VAPI not found"

    "${FRIDA_VALAC}" --version | grep -q -- '-frida' || \
        bbfatal "Frida-patched Vala compiler is required"

    install -m 0755 \
        "${UNPACKDIR}/frida-valac.in" \
        "${B}/frida-valac"

    sed -i \
        -e "s|@VALAC@|${FRIDA_VALAC}|g" \
        -e "s|@VAPIDIR@|${FRIDA_VAPIDIR}|g" \
        "${B}/frida-valac"

    for machine in cross native; do
        install -m 0644 \
            "${UNPACKDIR}/frida-core.${machine}.in" \
            "${B}/frida-core.${machine}"

        sed -i \
            -e "s|@FRIDA_VALAC@|${B}/frida-valac|g" \
            -e "s|@FRIDA_TARGET_VAPIDIR@|${FRIDA_TARGET_VAPIDIR}|g" \
            -e "s|@FRIDA_SUBSYSTEM@|${FRIDA_MESON_SUBSYSTEM}|g" \
            "${B}/frida-core.${machine}"
    done

    for package in frida-gum-1.0 gee-0.8; do
        test -f "${FRIDA_TARGET_VAPIDIR}/${package}.vapi" || \
            bbfatal "Target VAPI not found: ${package}"
    done
}

PACKAGES =+ "frida-server"

FILES:frida-server += "\
    ${bindir}/frida-server \
"

do_install:append() {
    if ${@bb.utils.contains('PACKAGECONFIG', 'compiler', 'true', 'false', d)}; then
        "${PYTHON}" "${UNPACKDIR}/compiler-notices.py" \
            "${UNPACKDIR}/${GO_MOD_CACHE_DIR}" "${UNPACKDIR}/frida-compiler-npm" \
            "${STAGING_LIBDIR_NATIVE}/go" "${COMMON_LICENSE_DIR}/MIT" \
            "${D}${FRIDA_COMPILER_NOTICE_DIR}/NOTICE"
    fi
}

do_install:append:class-target() {
    test -f "${D}${bindir}/frida-server" || \
        bbfatal "frida-server was not installed"
}
do_install:append:class-nativesdk() {
    library="${D}${libdir}/libfrida-core-1.0${SOLIBS}"

    test -f "${library}" || \
        bbfatal "Frida Core shared library not installed"

    if [ "${SDK_OS}" = "darwin21" ]; then
        frida_darwin_strip_build_rpath "$library"
    else
        "${STAGING_BINDIR_NATIVE}/patchelf" \
            --set-rpath '$ORIGIN/frida/lib' "$library"
    fi
}

FILES:${PN} += "\
    ${libdir}/girepository-1.0/Frida-1.0.typelib \
    ${FRIDA_COMPILER_NOTICE_DIR} \
"

FILES:${PN}-dev += "\
    ${datadir}/gir-1.0 \
    ${datadir}/vala/vapi \
"

FILES:${PN}:append:class-nativesdk = " ${libdir}/frida-1.0"
RDEPENDS:${PN}:append:class-nativesdk:linux = " nativesdk-frida-glib"

RDEPENDS:frida-server += "${@bb.utils.contains('PACKAGECONFIG', 'compiler', d.getVar('PN'), '', d)}"

# Frida Core installs an unversioned shared library, not a .so symlink.
SOLIBS:class-nativesdk = ".so"
SOLIBS:class-nativesdk:darwin21 = ".dylib"
FILES_SOLIBSDEV:class-nativesdk = ""

# SDK-host tools connect to frida-server remotely.
EXTRA_OEMESON:remove:class-nativesdk = "-Dlocal_backend=enabled"
EXTRA_OEMESON:append:class-nativesdk = " -Dlocal_backend=disabled"
