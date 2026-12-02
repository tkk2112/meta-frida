# SPDX-License-Identifier: MIT

SUMMARY = "Radare2 binary analysis libraries"
DESCRIPTION = "The Radare2 C libraries used by SwiftyR2 and Luma."
HOMEPAGE = "https://rada.re/"
LICENSE = "LGPL-3.0-only & LGPL-2.0-only & MIT & BSD-2-Clause & BSD-3-Clause & Apache-2.0 & Zlib"
LIC_FILES_CHKSUM = "\
    file://doc/licenses/LGPL-3.0-only.txt;md5=d3c4817090362806266c55c3d959d9d5 \
    file://doc/licenses/LGPL-2.0-only.txt;md5=0519e9788d9d3017f18961c931e4634c \
    file://doc/licenses/MIT.txt;md5=b3edfb3047f825648d633660a170f49c \
    file://doc/licenses/BSD-2-Clause.txt;md5=b0ba40c32c86dc93b83db8e2c07814e8 \
    file://doc/licenses/BSD-3-Clause.txt;md5=2a58dd750d04eda49691a3bc047d44ad \
    file://doc/licenses/Apache-2.0.txt;md5=de40553600761d2fa52f883e3d57c1e5 \
    file://doc/licenses/Zlib.txt;md5=c7ae59a05309a2c0681e7fa356305bd2 \
"

# nooelint: oelint.file.patchsignedoff - DCO sign-off requires the contributor’s attestation
SRC_URI = "\
    git://github.com/radareorg/radare2.git;protocol=https;nobranch=1;name=radare2 \
    git://github.com/radareorg/sdb.git;protocol=https;nobranch=1;name=sdb;destsuffix=meson-cache/sdb \
    git://github.com/quickjs-ng/quickjs.git;protocol=https;nobranch=1;name=qjs;destsuffix=meson-cache/qjs \
    git://github.com/capstone-engine/capstone.git;protocol=https;nobranch=1;name=capstone;destsuffix=meson-cache/capstone-v5 \
    git://github.com/trufae/otezip.git;protocol=https;nobranch=1;name=otezip;destsuffix=meson-cache/otezip \
    https://github.com/zyantific/zydis/releases/download/v4.1.0/zydis-amalgamated.tar.gz;name=zydis;unpack=0;downloadfilename=radare2-${PV}-zydis-amalgamated.tar.gz \
    file://0001-meson-use-build-machine-sdb-for-generated-data.patch \
    file://0002-sdb-meson-build-the-native-generator-with-the-build-compiler.patch;patchdir=${UNPACKDIR}/meson-cache/sdb \
"
SRCREV_radare2 = "0b48eab0fb5964ac8ed4dca24f85a6eb48d15459"
SRCREV_sdb = "a57df8d063df83c3d187e9eceba442fc4afaeb20"
SRCREV_qjs = "b51e5278439b2fa0510fbb1f3b3dff9f0064d5d7"
SRCREV_capstone = "51360daf925e50d4da383cff2278107e6ffd8074"
SRCREV_otezip = "c501074a6abe59e0511510daa4bdf522c40880b8"
SRCREV_FORMAT = "radare2_sdb_qjs_capstone_otezip"
SRC_URI[zydis.sha256sum] = "aa9b82be3a37a2998bd8e16cf583bbf2b6c3d80e97dc20504169dc32ca1ced59"

inherit meson pkgconfig

# Let Meson apply the upstream wraps to the BitBake-fetched source trees.
export MESON_PACKAGE_CACHE_DIR = "${UNPACKDIR}/meson-cache"

EXTRA_OEMESON = "\
    -Ddefault_library=static \
    -Dcli=disabled \
    -Dnogpl=true \
    -Denable_tests=false \
    -Denable_r2r=false \
    -Duse_webui=false \
"

do_configure:prepend() {
    ln -sf "${UNPACKDIR}/radare2-${PV}-zydis-amalgamated.tar.gz" "${MESON_PACKAGE_CACHE_DIR}/zydis-amalgamated.tar.gz"
}

BBCLASSEXTEND = "native nativesdk"
