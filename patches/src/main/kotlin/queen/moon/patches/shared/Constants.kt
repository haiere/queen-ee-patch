package queen.moon.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    /**
     * Daftar package Shopee dari 5 region.
     * Semua patch kompatibel dengan kelima package ini.
     */
    val SHOPEE_PACKAGES = listOf(
        "com.shopee.id",  // Indonesia
        "com.shopee.br",  // Brazil
        "com.shopee.ph",  // Philippines
        "com.shopee.my",  // Malaysia
        "com.shopee.vn"   // Vietnam
    )

    /**
     * Kompatibilitas untuk semua region Shopee.
     * Version = null berarti target versi terbaru (experimental).
     * Ganti dengan versi spesifik setelah testing.
     */
    val COMPATIBILITY_SHOPEE = Compatibility(
        name = "Shopee",
        packageName = "com.shopee.id",  // Primary package
        apkFileType = ApkFileType.APK,
        appIconColor = 0xEE4D2D,  // Shopee orange
        targets = listOf(
            AppTarget(version = null)  // Latest version (experimental)
        )
    )

    // Extension class paths
    const val EXTENSION_SETTINGS = "Lqueen/moon/extension/QueenMoonSettings;"
    const val EXTENSION_PRIVACY = "Lqueen/moon/extension/PrivacyGuard;"
    const val EXTENSION_PROMO = "Lqueen/moon/extension/PromoBlocker;"
    const val EXTENSION_THEME = "Lqueen/moon/extension/ThemeEngine;"
    const val EXTENSION_AUTO = "Lqueen/moon/extension/AutoTasker;"
    const val EXTENSION_SPOOF = "Lqueen/moon/extension/SignatureSpoof;"
    const val EXTENSION_MICROG = "Lqueen/moon/extension/MicroGHelper;"
}
