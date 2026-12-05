# SPDX-License-Identifier: MIT

SUMMARY = "Luma build inputs and launcher for a Darwin SDK"
DESCRIPTION = "Stages the pinned Luma project and its dependencies for an offline Xcode build."
HOMEPAGE = "https://luma.frida.re/"
LICENSE = "MIT & Apache-2.0 & BSD-2-Clause & BSD-3-Clause & wxWindows"
LIC_FILES_CHKSUM = "\
    file://LICENSE.md;md5=e073c33756a16c8f648699c4f1bc0f92 \
    file://${UNPACKDIR}/swift/frida-swift/COPYING;md5=daefb4ab251d39dd9ee9f663fcb00d09 \
    file://${UNPACKDIR}/swift/swift-nio/LICENSE.txt;md5=3b83ef96387f14655fc854ddc3c6bd57 \
    file://${UNPACKDIR}/swift/sparkle/vendor/LICENSE;md5=d06f4adefe480d1d740854e044c6f462 \
"

NO_GENERIC_LICENSE[wxWindows] = "${UNPACKDIR}/swift/frida-swift/COPYING"

DEPENDS = "cctools-port-crosssdk"

require luma-sources.inc

S = "${UNPACKDIR}/luma"
B = "${WORKDIR}/build"

inherit python3native

COMPATIBLE_HOST = "aarch64.*-darwin21"
INHIBIT_DEFAULT_DEPS = "1"

do_configure[noexec] = "1"

do_compile() {
    install -d "${B}/sdk-inputs"
    tar --exclude=.git -C "${UNPACKDIR}" -cf "${B}/sources.tar" luma swift
    tar -C "${B}/sdk-inputs" -xf "${B}/sources.tar"

    agent_staging="${B}/sdk-inputs/luma/build/.agent-staging"
    image_staging="${B}/sdk-inputs/luma/Sources/LumaCore/Resources/pharo-image"
    install -d "$agent_staging" "$image_staging"
    install -m 0644 "${S}/Agent/package.json" "${S}/Agent/package-lock.json" "$agent_staging/"
    install -m 0644 "${UNPACKDIR}/pharo/SwiftyPharo.image" "${UNPACKDIR}/pharo/SwiftyPharo.changes" "$image_staging/"

    export npm_config_cache="${B}/npm-cache" npm_config_offline=true
    npm cache add "${UNPACKDIR}"/npm/*.tgz
    cd "$agent_staging"
    npm ci --ignore-scripts --no-audit --no-fund

    "${PYTHON}" "${UNPACKDIR}/prepare-luma.py" "${B}/sdk-inputs"

    tar --sort=name --mtime="@${SOURCE_DATE_EPOCH}" --owner=0 --group=0 --numeric-owner \
        -C "${B}/sdk-inputs" -cf "${B}/luma-inputs.tar" luma swift
    gzip -n -f "${B}/luma-inputs.tar"
}

do_install() {
    install -Dm 0755 "${UNPACKDIR}/luma-build" "${D}${bindir}/luma-build"
    install -Dm 0644 "${UNPACKDIR}/package-luma.py" "${D}${libexecdir}/luma-build/package-luma.py"
    install -Dm 0755 "${UNPACKDIR}/swift-wrapper" "${D}${libexecdir}/luma-build/swift"
    install -Dm 0644 "${B}/luma-inputs.tar.gz" "${D}${datadir}/luma-builder/luma-inputs.tar.gz"
}

FILES:${PN} += "${libexecdir}/luma-build"

RDEPENDS:${PN} = "\
    nativesdk-frida-core \
    nativesdk-frida-json-glib \
    nativesdk-luma-shader-translate \
    nativesdk-pkgconf \
    nativesdk-python3-core \
    nativesdk-radare2 \
    nativesdk-xcode \
"

BBCLASSEXTEND = "nativesdk"
