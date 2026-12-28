package queen.moon.patches.automation

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import queen.moon.patches.shared.ShopeeMainActivityOnResumeFingerprint
import queen.moon.patches.shared.attachExtensionAndCompat

val autoCheckInPatch = bytecodePatch(
    name = "Daily check-in automation",
    description = "Automatically performs daily check-in. WARNING: may violate Shopee ToS; use at your own risk.",
    default = false,
) {
    attachExtensionAndCompat()
    execute {
        // Hook Shopee MainActivity.onResume → panggil AutoTasker.triggerCheckInFromHook()
        // Method asli tetap dijalankan setelahnya; trigger hanya menjadwalkan aksi.
        val method = ShopeeMainActivityOnResumeFingerprint.method
        method.addInstructions(
            0,
            """
                invoke-static {}, Lqueen/moon/extension/AutoTasker;->triggerCheckInFromHook()V
            """.trimIndent()
        )
    }
}