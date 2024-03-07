inherit module

SUMMARY = "QCOM SYNX Driver"
DESCRIPTION = "SYNX FRAMEWORK DRIVER"

LICENSE          = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=801f80980d171dd6425610833a22dbe6"

FILESPATH   =+ "${WORKSPACE}:"
SRC_URI = "file://synx-kernel/"

S = "${WORKDIR}/synx-kernel"

# The inherit of module.bbclass will automatically name module packages with
# "kernel-module-" prefix as required by the oe-core build environment.

RPROVIDES_${PN} += "kernel-module-synx-kernel"

#load ipclite and synx-driver on boot time
KERNEL_MODULE_AUTOLOAD += "ipclite_stub synx-driver"