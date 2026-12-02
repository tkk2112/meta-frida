# SPDX-License-Identifier: MIT

SUMMARY = "Luma GLSL to Metal shader translator"
DESCRIPTION = "Builds Luma's C shader translation API against packaged shader libraries."
HOMEPAGE = "https://luma.frida.re/"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE.md;md5=e073c33756a16c8f648699c4f1bc0f92"

DEPENDS = "glslang spirv-translator"

SRC_URI = "\
    git://github.com/frida/luma.git;protocol=https;nobranch=1;destsuffix=luma \
    file://CMakeLists.txt \
    file://luma-shader-translate.pc.in \
"
SRCREV = "4712b69a4d3d59c385ab80f4a3b4cac1ccc2b1a6"

S = "${UNPACKDIR}/luma"

inherit cmake

OECMAKE_SOURCEPATH = "${UNPACKDIR}"
EXTRA_OECMAKE = "-DLUMA_VERSION=${PV}"

BBCLASSEXTEND = "native nativesdk"
