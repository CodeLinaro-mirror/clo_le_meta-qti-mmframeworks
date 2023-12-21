inherit module

SUMMARY = "QCOM SYNX Driver"
DESCRIPTION = "SYNX FRAMEWORK DRIVER"

LICENSE          = "GPL-2.0"
LIC_FILES_CHKSUM = "file://msm/synx/synx_api.h;beginline=2;endline=4;md5=a64ad19e08299d458a6a74ea0c4f61e3"

FILESPATH   =+ "${WORKSPACE}:"
SRC_URI = "file://synx-kernel/"

S = "${WORKDIR}/synx-kernel"

# The inherit of module.bbclass will automatically name module packages with
# "kernel-module-" prefix as required by the oe-core build environment.

RPROVIDES_${PN} += "kernel-module-synx-kernel"
