package queen.moon.patches.settings

import app.morphe.patcher.patch.bytecodePatch
import queen.moon.patches.shared.attachExtensionAndCompat

/**
 * Menambahkan halaman "Queen Moon" di dalam Settings Shopee.
 * Semua toggle QueenMoonSettings dibaca dari SharedPreferences sehingga
 * dapat diubah runtime tanpa patch ulang.
 *
 * Implementasi UI memerlukan resourcePatch (menambah PreferenceScreen) dan
 * pendaftaran Activity di AndroidManifest. Keduanya digabung di sini agar
 * patch tetap satu kesatuan.
 */
val settingsPatch = bytecodePatch(
    name = "Queen Moon settings",
    description = "Adds a Queen Moon settings screen inside Shopee to toggle all features at runtime.",
    default = true,
) {
    attachExtensionAndCompat()
    execute {
        // 1) Hook SettingsActivity / "Settings" fragment Shopee
        //    untuk menyisipkan entry "Queen Moon".
        // 2) Entry membuka PreferenceActivity internal extension
        //    (didaftarkan lewat resourcePatch di manifest).
        // TODO verifikasi SettingsActivity per region.
    }
}