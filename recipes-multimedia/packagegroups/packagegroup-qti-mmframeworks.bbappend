LICENSE +="& BSD-3-Clause-Clear"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/BSD-3-Clause-Clear;md5=7a434440b651f4a472ca93716d01033a"
PACKAGE_ARCH = "${MACHINE_ARCH}"

PACKAGES = "${PN}"

RDEPENDS_packagegroup-qti-mmframeworks += " \
    synx-devicetree \
    synx-kernel \
    "
RDEPENDS:${PN} += " synx-devicetree "
RDEPENDS:${PN} += " synx-kernel "

