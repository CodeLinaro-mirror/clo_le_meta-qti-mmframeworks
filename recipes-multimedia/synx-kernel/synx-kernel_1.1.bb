inherit linux-kernel-base deploy

SUMMARY = "QCOM SYNX Driver"
DESCRIPTION = "SYNX FRAMEWORK DRIVER"

LICENSE          = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=801f80980d171dd6425610833a22dbe6"

#DEPENDS += "virtual/kernel"
#####Add for DDK
DDK_BUILD ?= "false"
DEPENDS += "${@bb.utils.contains('DDK_BUILD', 'false', 'virtual/kernel', 'rsync-native', d)}"
OVERRIDES:append = "${@':ddk_build' if d.getVar('DDK_BUILD') == 'true' else ''}"

FILESEXTRAPATHS:prepend := "${WORKSPACE}:"
SRC_URI += "file://vendor/qcom/opensource/synx-kernel/"
SRC_URI += "file://synx_load.conf"
S = "${WORKDIR}/vendor/qcom/opensource/synx-kernel"


KERNEL_VERSION = "${@get_kernelversion_file("${STAGING_KERNEL_BUILDDIR}")}"
EXT_MODULES = "${@os.path.relpath("${S}", "${KERNEL_PLATFORM_PATH}")}"

do_configure[noexec] = "1"
do_compile[network] = "1"
do_compile[depends] += "virtual/kernel:do_shared_workdir"
do_compile[cleandirs] += "${WORKDIR}/out/${KERNEL_DEFCONFIG}"
do_compile() {
     cd ${KERNEL_PLATFORM_PATH}
     BUILD_CONFIG=msm-kernel/${KERNEL_CONFIG} \
     EXT_MODULES=${EXT_MODULES} \
     KERNEL_KIT=${KERNEL_PREBUILT_PATH} \
     OUT_DIR=${WORKDIR}/out/${KERNEL_DEFCONFIG} \
     MODULE_OUT=${S} \
     INPLACE_COMPILE=y \
     MODULE_SYNX=y \
     MODULE_IPCLITE=y \
     ./build/build_module.sh
}

#####Add for DDK
do_compile:ddk_build() {
     cd ${KERNEL_PLATFORM_PATH}
     if [ ! -L "${KERNEL_PLATFORM_PATH}/vendor" ]; then
         ln -sf ${WORKSPACE}/vendor ${KERNEL_PLATFORM_PATH}/vendor
     fi
     if [ ! -L "${KERNEL_PLATFORM_PATH}/vendor/qcom/opensource/mm-drivers" ]; then
         ln -sf ${WORKSPACE}/display/vendor/qcom/opensource/mm-drivers  ${WORKSPACE}/vendor/qcom/opensource/mm-drivers
     fi

     ENABLE_DDK_BUILD=${DDK_BUILD} \
     TARGET_BOARD_PLATFORM=${TARGET_BOARD_PLATFORM} \
     BUILD_CONFIG=${KERNEL_BUILD_CONFIG} \
     VARIANT=${KERNEL_DEFCONFIG_VARIANT} \
     EXT_MODULES=${EXT_MODULES} \
     KERNEL_KIT=${KERNEL_PREBUILT_PATH} \
     OUT_DIR=${WORKDIR}/out/${KERNEL_DEFCONFIG} \
     MODULE_OUT=${S} \
     INPLACE_COMPILE=y \
     MODULE_SYNX=y \
     MODULE_IPCLITE=y \
     ./build/build_module.sh
}

do_install:ddk_build(){
    install -d ${D}${base_libdir}/modules/${KERNEL_VERSION}
    install -m 0755 ${S}/synx-driver.ko -D ${D}${base_libdir}/modules/${KERNEL_VERSION}
    install -m 0755 ${S}/ipclite.ko -D ${D}${base_libdir}/modules/${KERNEL_VERSION}

    ## for module autoload ##
    install -m 0755 ${WORKDIR}/synx_load.conf -D ${D}${sysconfdir}/modules-load.d/synx_load.conf

    ## install Module.symvers
    install -m 0755 ${S}/Module.symvers -D ${D}${base_libdir}/modules/${KERNEL_VERSION}/synx-kernel/Module.symvers
}

do_install() {
    install -d ${D}${base_libdir}/modules/${KERNEL_VERSION}
    install -m 0755 ${B}/msm/synx-driver.ko -D ${D}${base_libdir}/modules/${KERNEL_VERSION}
    install -m 0755 ${B}/msm/synx/ipclite.ko -D ${D}${base_libdir}/modules/${KERNEL_VERSION}

    ## for module autoload ##
    install -m 0755 ${WORKDIR}/synx_load.conf -D ${D}${sysconfdir}/modules-load.d/synx_load.conf

    ## install Module.symvers
    install -m 0755 ${B}/Module.symvers -D ${D}${base_libdir}/modules/${KERNEL_VERSION}/synx-kernel/Module.symvers
}

do_deploy() {
    install -d ${DEPLOYDIR}/kernel_modules
    for kmod in $(find ${B} -name "*.ko") ; do
        install -m 0644 $kmod ${DEPLOYDIR}/kernel_modules
    done
}

FILES:${PN} += "${sysconfdir}/*"
FILES:${PN} += "${base_libdir}/modules/${KERNEL_VERSION}/*"
