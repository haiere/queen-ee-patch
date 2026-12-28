package queen.moon.patches.navigation

import app.morphe.patcher.patch.bytecodePatch
import queen.moon.patches.shared.attachExtensionAndCompat

val directCoinsNavPatch = bytecodePatch(
    name = "Direct coins navigation",
    description = "Adds a shortcut to the Shopee Coins page.",
    default = false,
) {
    attachExtensionAndCompat()
    execute {
        // 1) Ambil CoinsActivity (CoinsActivityFingerprint.classDef)
        // 2) Tambahkan menu item di Settings yang memanggil Intent ke activity tsb.
        // TODO verifikasi activity Coins per region (fallback: deeplink).
    }
}