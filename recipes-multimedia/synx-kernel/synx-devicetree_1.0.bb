DESCRIPTION = "QTI SYNX Devicetree"

LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"

inherit linux-kernel-base deploy

PR = "r0"

FILESPATH   =. "${WORKSPACE}:"
SRC_URI     =  "file://vendor/qcom/opensource/synx-devicetree/"

S = "${WORKDIR}/vendor/qcom/opensource/synx-devicetree"

do_configure[depends] = "virtual/kernel:do_shared_workdir"
do_compile[cleandirs] += "${WORKDIR}/out/${KERNEL_DEFCONFIG}"
do_compile[lockfiles] = "${@ '${TMPDIR}/build_modules.lock' if d.getVar('MSM_KERNEL_VERSION') not in ['6.1', '6.6'] else ''}"

KERNEL_VERSION = "${@get_kernelversion_headers('${STAGING_KERNEL_BUILDDIR}')}"

EXT_MODULES = "${@os.path.relpath("${S}", "${KERNEL_PLATFORM_PATH}")}"

DEPENDS = "synx-kernel-header"

do_configure () {
	:
}

do_compile() {
    cd ${KERNEL_PLATFORM_PATH}
    BUILD_CONFIG=${KERNEL_BUILD_CONFIG} \
    EXT_MODULES=${EXT_MODULES} \
    KERNEL_KIT=${KERNEL_PREBUILT_PATH} \
    OUT_DIR=${WORKDIR}/out/${KERNEL_DEFCONFIG} \
    MODULE_OUT=${S} \
    INPLACE_COMPILE=y \
    KBUILD_OPTIONS+="KBUILD_DTC_INCLUDE=${RECIPE_SYSROOT}/usr/include" \
    ./build/build_module.sh dtbs
}

do_deploy() {
    install -d ${DEPLOYDIR}/tech_dtbs
    install -m 0644 ${S}/synx/*.dtbo ${DEPLOYDIR}/tech_dtbs
}

addtask do_deploy after do_install

FILES:${PN} += "${sysconfdir}/*"
FILES:${PN} += "${nonarch_base_libdir}/modules/${KERNEL_VERSION}/*"
ALLOW_EMPTY:${PN} = "1"
