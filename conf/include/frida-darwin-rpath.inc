# SPDX-License-Identifier: MIT

# Meson adds a build-time rpath when pkg-config finds the private GLib dylibs.
frida_darwin_strip_build_rpath() {
    local binary="$1"
    local build_rpath="${STAGING_LIBDIR}/frida/lib"
    local load_commands

    load_commands="$("${STAGING_BINDIR_TOOLCHAIN}/${TARGET_PREFIX}otool" -l "$binary")" || \
        bbfatal "Cannot read Mach-O load commands: $binary"

    if printf '%s\n' "$load_commands" | \
        awk -v path="$build_rpath" '$1 == "path" && $2 == path { found = 1 } END { exit !found }'
    then
        "${STAGING_BINDIR_TOOLCHAIN}/${TARGET_PREFIX}install_name_tool" \
            -delete_rpath "$build_rpath" "$binary"
    fi
}
