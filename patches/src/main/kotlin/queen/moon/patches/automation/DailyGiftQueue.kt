package queen.moon.patches.automation

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import queen.moon.patches.shared.ShopeeMainActivityOnResumeFingerprint
import queen.moon.patches.shared.attachExtensionAndCompat

val dailyGiftQueuePatch = bytecodePatch(
    name = "Daily gift queue",
    description = "Automatically processes daily gift queue. WARNING: may violate Shopee ToS; use at your own risk.",
    default = false,
) {
    attachExtensionAndCompat()
    execute {
        val method = ShopeeMainActivityOnResumeFingerprint.method
        method.addInstructions(
            0,
            """
                invoke-static {}, Lqueen/moon/extension/AutoTasker;->triggerDailyGiftFromHook()V
            """.trimIndent()
        )
    }
}