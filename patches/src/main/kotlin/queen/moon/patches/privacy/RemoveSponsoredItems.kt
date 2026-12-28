package queen.moon.patches.privacy

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import queen.moon.patches.shared.SplashAdFingerprint
import queen.moon.patches.shared.attachExtensionAndCompat

val removeSplashAdsPatch = bytecodePatch(
    name = "Remove splash ads",
    description = "Removes ads shown on the splash screen.",
    default = true,
) {
    attachExtensionAndCompat()
    execute {
        // SplashAdFingerprint.method bertipe void → cek hook di awal, kalau aktif return-void.
        val method = SplashAdFingerprint.method
        method.addInstructions(
            0,
            """
                invoke-static {}, Lqueen/moon/extension/PrivacyGuard;->shouldRemoveSplashAds()Z
                move-result v0
                if-eqz v0, :qm_splash_continue
                return-void
                :qm_splash_continue
            """.trimIndent()
        )
    }
}