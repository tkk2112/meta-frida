# SPDX-License-Identifier: MIT

SUMMARY = "Console image for Frida development and diagnostics"
DESCRIPTION = "Provides Frida Server, Core debug symbols, GDB, and strace."
LICENSE = "MIT"

IMAGE_INSTALL = "\
    packagegroup-core-boot \
    frida-server \
    frida-core-dbg \
    gdb \
    strace \
    ${CORE_IMAGE_EXTRA_INSTALL} \
"

inherit core-image
