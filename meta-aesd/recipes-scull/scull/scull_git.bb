SUMMARY = "scull kernel module"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

inherit module

# Use the HTTPS URL for your Assignment 7 repo
SRC_URI = "git://github.com/cu-ecen-aeld/assignment-7-Mayuresh-Pitale.git;protocol=https;branch=main \
           file://S98lddmodules"

SRCREV = "${AUTOREV}"
S = "${WORKDIR}/git"

# Robust configuration step
do_configure() {
    # Move to the source directory explicitly
    cd ${S}
    # Ensure the script is executable and run it using the shell
    chmod +x sys_build_lib.sh
    sh ./sys_build_lib.sh
}

# Ensure LDDINCDIR points to the root for headers
EXTRA_OEMAKE += " -C ${STAGING_KERNEL_DIR} M=${S}/scull LDDINCDIR=${S}"

inherit update-rc.d
INITSCRIPT_PACKAGES = "${PN}"
INITSCRIPT_NAME:${PN} = "S98lddmodules"

do_install() {
    # Install the module using the standard module class function
    module_do_install
    
    # Install the init script for startup/shutdown
    install -d ${D}${sysconfdir}/init.d
    install -m 0755 ${WORKDIR}/S98lddmodules ${D}${sysconfdir}/init.d/
}

FILES:${PN} += "${sysconfdir}/init.d/S98lddmodules"
