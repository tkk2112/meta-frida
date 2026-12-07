SRC_URI += "file://gtk-pkg-config-flags.py file://gtk-generate-gir.py file://gtk-offline-agent.py file://luma-swiftc.py file://luma-launcher"
# nooelint: oelint.vars.srcuridomains - npm and GitHub release archives are separately pinned.
SRC_URI:append = " \
    https://registry.npmjs.org/@types/frida-gum/-/frida-gum-19.13.0.tgz;sha256sum=cfa965b5117b1d42d2210e909fa9de65e7e5f90c773493cc64127e5385f90877;downloadfilename=luma-${PV}-types-frida-gum-19.13.0.tgz;subdir=npm;unpack=0 \
    https://registry.npmjs.org/@types/node/-/node-18.19.130.tgz;sha256sum=30e36412dac091a634407127bea2c712c55de136e33c2d234b1529bb876418ca;downloadfilename=luma-${PV}-types-node-18.19.130.tgz;subdir=npm;unpack=0 \
    https://registry.npmjs.org/frida-fs/-/frida-fs-8.1.2.tgz;sha256sum=de0d7302c1cfacff164ad87818df9258589aed475ad878f4655ec940a5b49722;downloadfilename=luma-${PV}-frida-fs-8.1.2.tgz;subdir=npm;unpack=0 \
    https://registry.npmjs.org/frida-itrace/-/frida-itrace-7.0.0.tgz;sha256sum=a1b6ba5da6880b977ccf61d7f92ebf96c26f6944ff6cf8dd22a08a3dcc3042d8;downloadfilename=luma-${PV}-frida-itrace-7.0.0.tgz;subdir=npm;unpack=0 \
    https://registry.npmjs.org/frida-java-bridge/-/frida-java-bridge-7.1.0.tgz;sha256sum=7538f7c4ec63192041e8423fe3b01b62428e920a1190543482b9f16b63ba110b;downloadfilename=luma-${PV}-frida-java-bridge-7.1.0.tgz;subdir=npm;unpack=0 \
    https://registry.npmjs.org/frida-remote-stream/-/frida-remote-stream-6.0.3.tgz;sha256sum=f885610932b052297c961f6b01665e85d3423daca5989a32ea083ed58cb14ae9;downloadfilename=luma-${PV}-frida-remote-stream-6.0.3.tgz;subdir=npm;unpack=0 \
    https://registry.npmjs.org/frida-swift-bridge/-/frida-swift-bridge-4.0.0-preview.1.tgz;sha256sum=caac4183307ef2982a0d92d639aea1a5ab0fa2830da944788ca370b8fe1eb842;downloadfilename=luma-${PV}-frida-swift-bridge-4.0.0-preview.1.tgz;subdir=npm;unpack=0 \
    https://registry.npmjs.org/tiny-typed-emitter/-/tiny-typed-emitter-2.1.0.tgz;sha256sum=3987c8bf8c418a308d1031d0ac7d0539c7ae9d85a1c383eab449cc8507e6ab3a;downloadfilename=luma-${PV}-tiny-typed-emitter-2.1.0.tgz;subdir=npm;unpack=0 \
    https://registry.npmjs.org/undici-types/-/undici-types-5.26.5.tgz;sha256sum=503bffdea1bee0526fb2ac75a4ac01ee5e712f251fabdeb8da4b408a519ed465;downloadfilename=luma-${PV}-undici-types-5.26.5.tgz;subdir=npm;unpack=0 \
    https://github.com/frida/SwiftyPharo/releases/download/vm-20261126.1/SwiftyPharo.image.zip;sha256sum=3805b244c5dea496d43a9ef243568c53aa65d875de7c512f15ba07a6aa983899;downloadfilename=luma-5.0.0-pharo-vm-20261126.1.zip;subdir=pharo \
"

do_compile() {
    swift_root="${STAGING_LIBEXECDIR_NATIVE}/swift-6.2"
    runtime="${RECIPE_SYSROOT}${libdir}/swift/linux"
    crt=$(find "${RECIPE_SYSROOT}${libdir}/${TARGET_SYS}" -name crtbeginS.o -print -quit)
    test -f "$crt"
    gcc_install_dir=$(dirname "$crt")
    cxx_headers="${RECIPE_SYSROOT}${includedir}/c++/${gcc_install_dir##*/}"
    export PATH="$swift_root/bin:$PATH"
    export USE_SYSTEM_FRIDA=1
    export LUMA_BITBAKE_GENERATED_SOURCES=1
    # BitBake generates these inputs before it builds the GTK product.
    grep -q '^let useGeneratedSources' "${S}/Package.swift" || sed -i '/^let lumaCoreExcludes/i let useGeneratedSources = usesXcodePackageResolution || ProcessInfo.processInfo.environment["LUMA_BITBAKE_GENERATED_SOURCES"] == "1"' "${S}/Package.swift"
    sed -i '/^let lumaCoreExcludes\|^let lumaCorePlugins\|^let lumaBundlePluginTargets/s/usesXcodePackageResolution/useGeneratedSources/' "${S}/Package.swift"
    swift_sysroot="${B}/swift-sysroot"
    mkdir -p "$swift_sysroot" "${B}/gir"
    ln -sfn "${RECIPE_SYSROOT}${base_prefix}/usr" "$swift_sysroot/usr"
    ln -sfn "${RECIPE_SYSROOT}${base_libdir}" "$swift_sysroot/lib"
    tar -xzf "${DEPLOY_DIR_IMAGE}/${LUMA_GIR_ARCHIVE}" -C "${B}/gir"
    export GIR_EXTRA_SEARCH_PATH="${B}/gir"
    export SWIFTPM_MODULECACHE_OVERRIDE="${B}/swiftpm-module-cache"
    export PKG_CONFIG_PATH="${RECIPE_SYSROOT}${libdir}/frida/lib/pkgconfig:${RECIPE_SYSROOT}${libdir}/pkgconfig:${RECIPE_SYSROOT}${datadir}/pkgconfig"
    export PKG_CONFIG_LIBDIR="$PKG_CONFIG_PATH"
    export PKG_CONFIG_SYSROOT_DIR="${RECIPE_SYSROOT}"
    export PKG_CONFIG_ALLOW_SYSTEM_CFLAGS=1
    unset PKG_CONFIG_ALLOW_SYSTEM_LIBS
    export PKG_CONFIG_SYSTEM_LIBRARY_PATH="${libdir}:${RECIPE_SYSROOT}${libdir}"

    pkg-config --exists gtk4 libadwaita-1 gtksourceview-5 r_core pharo-vm frida-core-1.0 librsvg-2.0 epoxy
    mkdir -p "${B}/pkgconfig" "${S}/LumaGtk/Sources/LumaGtk/Generated"
    "${S}/LumaGtk/Scripts/stage-pkg-config-for-swiftpm.sh" "${B}/pkgconfig"
    # SwiftPM reads the .pc file itself and preserves its library search order.
    sed 's|^Libs: |Libs: -L${RECIPE_SYSROOT}${libdir}/frida/lib |' \
        "${RECIPE_SYSROOT}${libdir}/pkgconfig/frida-core-1.0.pc" \
        > "${B}/pkgconfig/frida-core-1.0.pc"
    export PKG_CONFIG_PATH="${B}/pkgconfig:$PKG_CONFIG_PATH"
    glib-compile-resources --sourcedir "${S}/LumaGtk/Data/icons/hicolor" \
        --target "${S}/LumaGtk/Sources/LumaGtk/Generated/Icons.gresource" \
        "${S}/LumaGtk/Data/icons.gresource.xml"

    LUMA_GTK_PKG_CONFIG_FLAGS=$(python3 "${UNPACKDIR}/gtk-pkg-config-flags.py" "${S}/LumaGtk/Package.swift")
    export LUMA_GTK_PKG_CONFIG_FLAGS

    image="${S}/Sources/LumaCore/Resources/pharo-image"
    mkdir -p "$image"
    install -m 0644 "${UNPACKDIR}/pharo/SwiftyPharo.image" "${UNPACKDIR}/pharo/SwiftyPharo.changes" "$image/"
    generated="${S}/Sources/LumaCore/Generated"
    agent_staging="${B}/agent-staging"
    mkdir -p "$generated" "$agent_staging"
    install -m 0644 "${S}/Agent/package.json" "${S}/Agent/package-lock.json" "$agent_staging/"
    export npm_config_cache="${B}/npm-cache" npm_config_offline=true
    npm cache add "${UNPACKDIR}"/npm/*.tgz
    (cd "$agent_staging" && npm ci --ignore-scripts --no-audit --no-fund)

    python3 "${UNPACKDIR}/gtk-offline-agent.py" "${S}"

    interpreter="${RECIPE_SYSROOT}${base_libdir}/ld-linux-aarch64.so.1"
    swift_build() {
        swift build \
            --jobs 4 --sdk "$swift_sysroot" --triple aarch64-unknown-linux-gnu \
            -Xswiftc -sdk -Xswiftc "$swift_sysroot" \
            -Xswiftc -L -Xswiftc "${RECIPE_SYSROOT}${libdir}/frida/lib" \
            -Xswiftc -resource-dir -Xswiftc "$swift_root/lib/swift" \
            -Xswiftc -file-prefix-map -Xswiftc "${WORKDIR}=${TARGET_DBGSRC_DIR}" \
            -Xswiftc -file-compilation-dir -Xswiftc "${TARGET_DBGSRC_DIR}" \
            -Xswiftc -Xfrontend -Xswiftc -prefix-serialized-debugging-options \
            -Xcc "-ffile-prefix-map=${WORKDIR}=${TARGET_DBGSRC_DIR}" \
            -Xswiftc -Xclang-linker -Xswiftc "--gcc-install-dir=$gcc_install_dir" \
            -Xswiftc -Xclang-linker -Xswiftc "--sysroot=${RECIPE_SYSROOT}" \
            -Xswiftc -Xclang-linker -Xswiftc "-B${RECIPE_SYSROOT}${libdir}" \
            -Xlinker -L -Xlinker "${RECIPE_SYSROOT}${base_libdir}" \
            -Xlinker -L -Xlinker "${RECIPE_SYSROOT}${libdir}" \
            -Xlinker --dynamic-linker -Xlinker "$interpreter" \
            -Xlinker -rpath -Xlinker "${RECIPE_SYSROOT}${libdir}:$runtime" \
            -Xcc --sysroot="$swift_sysroot" \
            -Xcxx -isystem -Xcxx "$cxx_headers" \
            -Xcxx -isystem -Xcxx "$cxx_headers/${TARGET_SYS}" \
            -Xlinker -rpath-link -Xlinker "${RECIPE_SYSROOT}${libdir}/frida/lib:${RECIPE_SYSROOT}${base_libdir}:${RECIPE_SYSROOT}${libdir}:$runtime" -Xlinker -L -Xlinker "$runtime" "$@"
    }

    for tool in LumaVersionWriter LumaBundleCompiler LumaShaderCompiler; do
        swift_build --package-path "${S}" --scratch-path "${B}/gtk-tools" --product "$tool"
    done
    tools="${B}/gtk-tools/aarch64-unknown-linux-gnu/debug"
    loader="$interpreter"
    library_path="${RECIPE_SYSROOT}${libdir}/frida/lib:${RECIPE_SYSROOT}${base_libdir}:${RECIPE_SYSROOT}${libdir}:$runtime"
    "$loader" --library-path "$library_path" "$tools/LumaVersionWriter" "${S}" "$generated/LumaVersion.swift" "${PV}"
    "$loader" --library-path "$library_path" "$tools/LumaBundleCompiler" --config "${S}/Agent/bundle.json" --project-root "${S}" --staging-dir "$agent_staging" --no-lockfile-update
    "$loader" --library-path "$library_path" "$tools/LumaShaderCompiler" --shader-dir "${S}/Shaders" --swift-out "$generated/ShaderEffects.swift"
    python3 "${UNPACKDIR}/gtk-generate-gir.py" "${UNPACKDIR}/swift" --prepare
    swift_build --package-path "${UNPACKDIR}/swift/gir2swift" --scratch-path "${B}/gir-tools" --product gir2swift
    python3 "${UNPACKDIR}/gtk-generate-gir.py" "${UNPACKDIR}/swift" \
        "$loader" --library-path "$library_path" "${B}/gir-tools/aarch64-unknown-linux-gnu/debug/gir2swift"
    if ! pkg-config --exists graphite2; then
        sed -i '/^[[:space:]]*link "graphite2"$/d' \
            "${UNPACKDIR}/swift/swiftharfbuzz/Sources/CHarfBuzz/module.modulemap"
    fi
    for file in \
        frida-swift/Frida/Generated.swift \
        swiftgobject/Sources/GLibObject/GLibValue.swift \
        grdb.swift/GRDB/Dump/Database+Dump.swift; do
        source="${UNPACKDIR}/swift/$file"
        grep -q '^#sourceLocation(file: "' "$source" || \
            sed -i "1i#sourceLocation(file: \"$file\", line: 1)" "$source"
    done
    install -Dm 0755 "${UNPACKDIR}/luma-swiftc.py" "${B}/bin/swiftc"
    export SWIFT_EXEC="${B}/bin/swiftc"
    export LUMA_SWIFTC="$swift_root/bin/swiftc" LUMA_SWIFT_BUILD="${B}/gtk-build"
    # The SDK binutils reserve space in .interp for the installer.
    interpreter="${base_libdir}/ld-linux-aarch64.so.1"
    sdk_linker=$(command -v "${TARGET_PREFIX}ld.bfd")
    swift_build --package-path "${S}/LumaGtk" --scratch-path "${B}/gtk-build" --product LumaGtk \
        -Xswiftc -Xclang-linker -Xswiftc "--ld-path=$sdk_linker"
}
addtask compile after do_resolve
do_compile[dirs] = "${B}"
