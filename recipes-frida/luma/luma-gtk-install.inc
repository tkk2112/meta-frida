inherit gtk-icon-cache mime mime-xdg

LUMA_APP_DIR = "${libexecdir}/luma"
LUMA_LIB_DIR = "${@os.path.relpath(d.getVar('libdir'), d.getVar('LUMA_APP_DIR'))}"

do_install() {
    products="${B}/gtk-build/aarch64-unknown-linux-gnu/debug"
    app="${D}${LUMA_APP_DIR}"
    install -Dm 0755 "$products/LumaGtk" "$app/LumaGtk"
    # Swift embeds build-time SDK and plugin paths in this debugger-only section.
    ${OBJCOPY} --remove-section=.swift_ast "$app/LumaGtk"
    "${STAGING_BINDIR_NATIVE}/patchelf" \
        --set-rpath '$ORIGIN/${LUMA_LIB_DIR}/frida/lib:$ORIGIN/${LUMA_LIB_DIR}/swift/linux' \
        "$app/LumaGtk"
    for resources in "$products"/*.resources; do
        test -d "$resources"
        cp -R --no-preserve=ownership "$resources" "$app/"
    done

    install -Dm 0755 "${UNPACKDIR}/luma-launcher" "${D}${bindir}/luma"
    install -Dm 0644 "${S}/LumaGtk/Data/re.frida.Luma.desktop" \
        "${D}${datadir}/applications/re.frida.Luma.desktop"
    install -Dm 0644 "${S}/LumaGtk/Data/re.frida.Luma.xml" \
        "${D}${datadir}/mime/packages/re.frida.Luma.xml"
    for size in 32 48 64 128 256 512; do
        icon="icons/hicolor/${size}x${size}/apps/re.frida.Luma.png"
        install -Dm 0644 "${S}/LumaGtk/Data/$icon" "${D}${datadir}/$icon"
    done
}

FILES:${PN} += "${LUMA_APP_DIR} ${datadir}/mime/packages/re.frida.Luma.xml"

RDEPENDS:${PN} += "nativesdk-frida-core nativesdk-frida-glib nativesdk-swift-runtime"
