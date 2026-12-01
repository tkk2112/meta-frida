# SPDX-License-Identifier: MIT

FRIDA_DARWIN_CLANG = "\
    ${STAGING_BINDIR_NATIVE}/clang \
    --target=arm64-apple-macos \
    ${@' '.join(flag for flag in (d.getVar('OSX_TOOLCHAIN_OPTIONS') or '').split() if flag.startswith('-mmacosx-version-min='))} \
    --sysroot=${RECIPE_SYSROOT} \
    -isystem ${RECIPE_SYSROOT}${SDKPATHNATIVE}/runtime/usr/include \
    -F${RECIPE_SYSROOT}${SDKPATHNATIVE}/runtime/System/Library/Frameworks \
"

FRIDA_DARWIN_LINK_FLAGS = "${LDFLAGS} ${FRIDA_DARWIN_TOOLCHAIN_LINK_FLAGS}"

FRIDA_DARWIN_TOOLCHAIN_LINK_FLAGS = "\
    --ld-path=${STAGING_BINDIR_TOOLCHAIN}/${TARGET_PREFIX}ld \
    -L${RECIPE_SYSROOT}${SDKPATHNATIVE}/usr/lib \
    -L${RECIPE_SYSROOT}${SDKPATHNATIVE}/runtime/usr/lib \
    -L${RECIPE_SYSROOT}${SDKPATHNATIVE}/runtime/usr/lib/system \
    -F${RECIPE_SYSROOT}${SDKPATHNATIVE}/runtime/System/Library/Frameworks \
"
