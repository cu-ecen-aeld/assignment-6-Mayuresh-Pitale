SUMMARY = "misc-modules kernel modules"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

inherit module

SRC_URI = "git://github.com/cu-ecen-aeld/assignment-7-Mayuresh-Pitale.git;protocol=https;branch=main"

SRCREV = "${AUTOREV}"
S = "${WORKDIR}/git"

# Robust configuration step
do_configure() {
    cd ${S}
    chmod +x sys_build_lib.sh
    sh ./sys_build_lib.sh
}

# Ensure LDDINCDIR points to the root for headers
EXTRA_OEMAKE += " -C ${STAGING_KERNEL_DIR} M=${S}/misc-modules LDDINCDIR=${S}"

do_install() {
    module_do_install
}
