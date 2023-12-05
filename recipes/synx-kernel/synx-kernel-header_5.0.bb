inherit autotools


HOMEPAGE         = "http://support.cdmatech.com"
LICENSE = "GPL-2.0"
LIC_FILES_CHKSUM = "file://synx_header.h;beginline=2;endline=4;md5=0c8a14e1cdcc238dcab7cc9dfdc23cba"
DESCRIPTION = "${SYNX FRAMEWORK DRIVER}"


FILESPATH =+ "${WORKSPACE}/synx-kernel:"
SRC_URI  = "file://include/uapi/synx/media"

S = "${WORKDIR}/include/uapi/synx/media"

do_compile[noexec] = "1"

ALLOW_EMPTY_${PN} = "1"

PACKAGE_ARCH    ?= "${MACHINE_ARCH}"
do_install(){
    install -d ${D}${includedir}
   install -m 0644 ${S}/synx_header.h  ${D}${includedir}
}
