# SPDX-License-Identifier: MIT

SUMMARY = "Pharo virtual machine core for SwiftyPharo"
DESCRIPTION = "Shared Pharo virtual machine core for the pinned SwiftyPharo image."
HOMEPAGE = "https://pharo.org/"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=a32efb533625041ac8348215138c8b55"

DEPENDS = "libffi openssl util-linux-libuuid"

# CoInterpreter generated from VMMaker 47ac9a9f7ec7 using Pharo VM
# 12.0.5-beta (7884d2853). The archive contains only generated C and headers.
# nooelint: oelint.file.patchsignedoff - DCO sign-off requires the contributor’s attestation.
SRC_URI = "\
    git://github.com/frida-forks/pharo-vm.git;protocol=https;nobranch=1 \
    file://pharo-cointerpreter-47ac9a9f7ec7.tar.gz;subdir=${BP}/slang \
    file://0001-meson-only-query-subsystem-on-Darwin.patch \
"
SRCREV = "eb58994863d89a200034cc868fa51dac68e55011"

inherit meson pkgconfig

EXTRA_OEMESON = "-Dflavour=CoInterpreter -Dstatic_plugins=all -Dgenerated_dir=slang"

SOLIBS = ".so"
FILES_SOLIBSDEV = ""

BBCLASSEXTEND = "nativesdk"
