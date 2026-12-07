# SPDX-License-Identifier: MIT

SUMMARY = "GIR inputs for Luma's GTK bindings"
DESCRIPTION = "Deploys the generated GTK introspection inputs used by the Linux Luma SDK build."
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

DEPENDS = "gtk4 gtksourceview5 libadwaita"

SRC_URI = ""

inherit deploy

S = "${UNPACKDIR}"
PACKAGE_ARCH = "${MACHINE_ARCH}"
INHIBIT_DEFAULT_DEPS = "1"

do_deploy() {
    tar --sort=name --mtime="@${SOURCE_DATE_EPOCH}" --owner=0 --group=0 --numeric-owner \
        -C "${RECIPE_SYSROOT}${datadir}/gir-1.0" -cf "${B}/luma-gtk-gir.tar" .
    gzip -n -c "${B}/luma-gtk-gir.tar" > "${DEPLOYDIR}/luma-gtk-gir-${MACHINE}.tar.gz"
}
addtask deploy after do_prepare_recipe_sysroot do_deploy_source_date_epoch
