inherit module deploy

SUMMARY = "QCOM SYNX Driver"
DESCRIPTION = "SYNX FRAMEWORK DRIVER"
DEFAULT_PREFERENCE = "-1"
LICENSE          = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=801f80980d171dd6425610833a22dbe6"
PACKAGE_ARCH  ?= "${MACHINE_ARCH}"

FILESEXTRAPATHS:prepend := "${WORKSPACE}:"
SRC_URI += "file://vendor/qcom/opensource/synx-kernel/"
SRC_URI += "file://synx_load.conf"
S = "${WORKDIR}/vendor/qcom/opensource/synx-kernel"

DEPENDS += "virtual/kernel-toolchain-native"
DEPENDS:append:aarch64 = " libgcc"
RPROVIDES:${PN} = "kernel-module-ipclite-${KERNEL_VERSION}"
RPROVIDES:${PN} += "kernel-module-synx-driver-${KERNEL_VERSION}"
PROVIDES= "kernel-module-synx-kernel"
KERNEL_MODULES = "ipclite synx-driver"
EXTRA_OEMAKE += "M=${S}"
EXTRA_OEMAKE += "TARGET=${MACHINE}"
KERNEL_CC = "${STAGING_BINDIR_NATIVE}/clang/bin/clang -target ${TARGET_ARCH}${TARGET_VENDOR}-${TARGET_OS}"
MAKE_TARGETS = "modules"

do_install() {
    install -d ${D}${base_libdir}/modules/${KERNEL_VERSION}/
    install -m 0755 ${B}/msm/synx-driver.ko -D ${D}${base_libdir}/modules/${KERNEL_VERSION}
    install -m 0755 ${B}/msm/synx/ipclite.ko -D ${D}${base_libdir}/modules/${KERNEL_VERSION}
    ## for module autoload ##
    install -m 0755 ${WORKDIR}/synx_load.conf -D ${D}${sysconfdir}/modules-load.d/synx_load.conf

    ## install Module.symvers
    install -m 0755 ${B}/Module.symvers -D ${D}${includedir}/kernel-module-synx-kernel/Module.symvers
}

do_deploy() {
    install -d ${DEPLOYDIR}/kernel_modules
    for kmod in $(find ${B} -name "*.ko") ; do
        install -m 0644 $kmod ${DEPLOYDIR}/kernel_modules
    done
}

FILES:${PN} += "${sysconfdir}/*"
FILES:${PN} += "${base_libdir}/modules/${KERNEL_VERSION}/*"
