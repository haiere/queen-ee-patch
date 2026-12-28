package queen.moon.patches.theme

import app.morphe.patcher.patch.bytecodePatch
import queen.moon.patches.shared.attachExtensionAndCompat

val forceDarkModePatch = bytecodePatch(
    name = "Dark mode",
    description = "Forces dark theme across all screens, including WebView.",
    default = false,
) {
    attachExtensionAndCompat()
    execute {
        // 1) AppCompatDelegate.setDefaultNightMode(MODE_NIGHT_YES) dipanggil dari Application.onCreate.
        //    Hook: sisipkan panggilan di method onCreate Application:
        //    const/4 v0, 0x2
        //    invoke-static {v0}, Landroidx/appcompat/app/AppCompatDelegate;->setDefaultNightMode(I)V
        // 2) WebView force-dark: WebSettingsCompat.setForceDark (deprecated) atau
        //    setAlgorithmicDarkeningAllowed(true) di API 33+.
        // TODO verifikasi method Application.onCreate Shopee.
    }
}