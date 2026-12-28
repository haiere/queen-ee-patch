package app.queenmoon.patches.shared

import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.AppTarget

val COMPATIBILITY_SHOPEE = Compatibility(
    packageName = "com.shopee.id",          // primary; see note below
    name = "Shopee",
    description = "Shopee multi-region (ID/BR/PH/MY/VN).",
    targets = listOf(
        AppTarget(version = "3.87.12", versionCodes = mapOf(/* ABI→code */)),
        AppTarget(version = "3.88.15"),
    ),
).including(
    // derived variants for the other regions
    packageName = "com.shopee.br",
    packageName = "com.shopee.ph",
    packageName = "com.shopee.my",
    packageName = "com.shopee.vn",
)
