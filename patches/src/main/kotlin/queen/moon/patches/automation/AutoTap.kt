package queen.moon.patches.automation

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import queen.moon.patches.shared.ShopeeMainActivityOnResumeFingerprint
import queen.moon.patches.shared.attachExtensionAndCompat

val autoTapPatch = bytecodePatch(
    name = "Auto tap / Win free taps",
    description = "Automatically taps in in-app tap games and 'Win free taps'. WARNING: may violate Shopee ToS; use at your own risk.",
    default = false,
) {
    attachExtensionAndCompat()
    execute {
        val method = ShopeeMainActivityOnResumeFingerprint.method
        method.addInstructions(
            0,
            """
                invoke-static {}, Lqueen/moon/extension/AutoTasker;->triggerAutoTapFromHook()V
            """.trimIndent()
        )
    }
}