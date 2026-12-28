package queen.moon.patches.privacy

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import queen.moon.patches.shared.OpenInAppBannerFingerprint
import queen.moon.patches.shared.attachExtensionAndCompat

val removeOpenInAppBannerPatch = bytecodePatch(
    name = "Remove 'Open in app' banner",
    description = "Hides the 'Open in app' banner shown on web views and deeplink fallbacks.",
    default = true,
) {
    attachExtensionAndCompat()
    execute {
        // Method menampilkan banner bertipe void → short-circuit.
        val method = OpenInAppBannerFingerprint.method
        method.addInstructions(
            0,
            """
                invoke-static {}, Lqueen/moon/extension/PrivacyGuard;->shouldRemoveOpenInApp()Z
                move-result v0
                if-eqz v0, :qm_openinapp_continue
                return-void
                :qm_openinapp_continue
            """.trimIndent()
        )
    }
}