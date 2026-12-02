# SPDX-License-Identifier: MIT

SUMMARY = "SPIR-V shader reflection and translation"
DESCRIPTION = "A command-line tool and libraries for translating SPIR-V shaders to Metal and other shading languages."
HOMEPAGE = "https://github.com/KhronosGroup/SPIRV-Cross"
LICENSE = "Apache-2.0 & MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=3b83ef96387f14655fc854ddc3c6bd57 \
                    file://LICENSES/MIT.txt;md5=38aa75cf4c4c87f018227d5ec9638d75"

# OE maps -cross- dependencies to build tools in native recipes.
PROVIDES:append:class-target = " spirv-translator"
PROVIDES:append:class-native = " spirv-translator-native"
PROVIDES:append:class-nativesdk = " nativesdk-spirv-translator"

SRC_URI = "git://github.com/KhronosGroup/SPIRV-Cross.git;protocol=https;nobranch=1;tag=vulkan-sdk-${PV}"
SRCREV = "2275d0efc4f2fa46851035d9d3c67c105bc8b99e"

inherit cmake

EXTRA_OECMAKE = "\
    -DSPIRV_CROSS_ENABLE_TESTS=OFF \
    -DSPIRV_CROSS_FORCE_PIC=ON \
"

FILES:${PN}-dev += "${datadir}/spirv_cross_*"

BBCLASSEXTEND = "native nativesdk"
