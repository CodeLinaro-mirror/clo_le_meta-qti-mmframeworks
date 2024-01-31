inherit autotools

DESCRIPTION = "SYNX FRAMEWORK DRIVER"

LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=801f80980d171dd6425610833a22dbe6"


FILESPATH =+ "${WORKSPACE}/synx-kernel:"
SRC_URI  = "file://include/uapi/synx/media"

S = "${WORKDIR}/include/uapi/synx/media"

do_compile[noexec] = "1"

ALLOW_EMPTY_${PN} = "1"

PACKAGE_ARCH    ?= "${MACHINE_ARCH}"
do_install(){
    install -d ${D}${includedir}
   install -m 0755 ${S}/synx_header.h  ${D}${includedir}
}
