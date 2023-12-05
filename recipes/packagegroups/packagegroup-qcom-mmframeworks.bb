SUMMARY = "QTI Synx Proprietary Package Group"

PACKAGE_ARCH = "${MACHINE_ARCH}"
inherit packagegroup

PACKAGES = "\
    packagegroup-qcom-mmframeworks \
    "
RDEPENDS:packagegroup-qcom-mmframeworks += " \
    synx-kernel \
    "

