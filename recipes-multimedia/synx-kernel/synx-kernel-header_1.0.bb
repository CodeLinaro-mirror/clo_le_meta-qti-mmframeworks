inherit autotools

DESCRIPTION = "SYNX FRAMEWORK Headers"

LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=801f80980d171dd6425610833a22dbe6"


PACKAGE_ARCH = "${MACHINE_ARCH}"

PR = "r0"

FILESEXTRAPATHS:prepend := "${WORKSPACE}:"
do_compile[noexec] = "1"

SRC_URI    =  "file://vendor/qcom/opensource/synx-kernel/"
S = "${WORKDIR}/vendor/qcom/opensource/synx-kernel"

do_install() {
    ## install synx kernel headers
    install -d ${D}/${includedir}
    install -m 0755 ${S}/msm/synx/synx_api.h -D ${D}/${includedir}
    install -m 0755 ${S}/msm/synx/synx_err.h -D ${D}/${includedir}
    if [ -f "${S}/msm/synx/synx_extension_api.h" ]; then
    install -m 0755 ${S}/msm/synx/synx_extension_api.h -D ${D}/${includedir}
    fi
    install -m 0755 ${S}/include/uapi/synx/media/*.h -D ${D}/${includedir}
    install -d -p ${D}${includedir}/dt-bindings
    install ${S}/dt-bindings/*.h ${D}${includedir}/dt-bindings
}
