#!/bin/bash
set -eo pipefail

if [[ "$(uname -s)" != Darwin ]]; then
    echo "Error: this SDK installer requires macOS" >&2
    exit 1
fi

case "@SDK_ARCH@" in
    aarch64|arm64) expected_arch=arm64 ;;
    x86_64)        expected_arch=x86_64 ;;
    *)
        echo "Unsupported SDK architecture: @SDK_ARCH@" >&2
        exit 1
        ;;
esac

if [[ "$(uname -m)" != "$expected_arch" ]]; then
    echo "SDK requires $expected_arch" >&2
    exit 1
fi

if [[ "@SDK_ARCHIVE_TYPE@" != tar.xz ]]; then
    echo "Unsupported SDK archive type: @SDK_ARCHIVE_TYPE@" >&2
    exit 1
fi

destination="@SDKPATHINSTALL@"
automatic=no

while getopts ":yd:" option; do
    case "$option" in
        y) automatic=yes ;;
        d) destination="$OPTARG" ;;
        *)
            echo "Usage: $0 [-y] [-d directory]" >&2
            exit 2
            ;;
    esac
done

[[ "$destination" = /* ]] || {
    echo "SDK installation requires an absolute path" >&2
    exit 1
}

# Standard SDK, not an extensible SDK.
SDK_EXTENSIBLE=0

@SDK_PRE_INSTALL_COMMAND@

if [[ -e "$destination/environment-setup-@REAL_MULTIMACH_TARGET_SYS@" ]]; then
    echo "An SDK is already installed at $destination" >&2
    exit 1
fi

if [[ "$automatic" != yes ]]; then
    read -r -p "Install SDK to $destination? [Y/n] " answer
    case "$answer" in
        ""|y|Y) ;;
        *) exit 1 ;;
    esac
fi

mkdir -p "$destination"
destination="$(cd "$destination" && pwd -P)"

echo "=== Extract SDK ==="

marker="$(
    LC_ALL=C grep -anm1 '^MARKER:$' "$0" |
        cut -d: -f1
)"

[[ -n "$marker" ]] || {
    echo "Cannot locate SDK payload" >&2
    exit 1
}

payload_offset=$((marker + 1))

tail -n +"$payload_offset" "$0" |
    /usr/bin/tar -xJf - -C "$destination"

echo "=== Relocate SDK text files ==="

old_path="@SDKPATH@"

# Escape characters special to the sed replacement.
replacement="$(
    printf '%s' "$destination" |
        /usr/bin/sed 's/[\\|&]/\\&/g'
)"

while IFS= read -r -d '' path; do
    if LC_ALL=C /usr/bin/grep -IqF "$old_path" "$path"; then
        /usr/bin/sed -i '' \
            "s|$old_path|$replacement|g" "$path"
    fi
done < <(find "$destination" -type f -print0)

sign_macho() {
    while IFS= read -r -d '' path; do
        case "$(/usr/bin/file -b "$path")" in
            *Mach-O*)
                if ! /usr/bin/codesign --verify "$path" >/dev/null 2>&1; then
                    /usr/bin/codesign --force --sign - "$path" >/dev/null
                fi
                /usr/bin/codesign --verify "$path"
                ;;
        esac
    done < <(/usr/bin/find "$destination/sysroots" -type f -print0)
}

echo "=== Sign SDK-native binaries ==="
sign_macho

@SDK_POST_INSTALL_COMMAND@

post_relocate="$destination/post-relocate-setup.sh"
if [[ -f "$post_relocate" ]]; then
    echo "=== Run SDK post-relocation hooks ==="
    /bin/sh "$post_relocate" "$destination" "$old_path"
    rm -f "$post_relocate"
fi

echo "=== Verify final Mach-O signatures ==="
sign_macho

echo "SDK installed successfully."

for environment in "$destination"/environment-setup-*; do
    [[ -f "$environment" ]] || continue
    echo "Source: $environment"
done

exit 0

MARKER:
