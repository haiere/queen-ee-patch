package queen.moon.patches.automation

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import queen.moon.patches.shared.ShopeeMainActivityOnResumeFingerprint
import queen.moon.patches.shared.attachExtensionAndCompat

val farmWateringPatch = bytecodePatch(
    name = "Farm watering assistance",
    description = "Automatically waters neighbors' farms. WARNING: may violate Shopee ToS; use at your own risk.",
    default = false,
) {
    attachExtensionAndCompat()
    execute {
        val method = ShopeeMainActivityOnResumeFingerprint.method
        method.addInstructions(
            0,
            """
                invoke-static {}, Lqueen/moon/extension/AutoTasker;->triggerFarmWateringFromHook()V
            """.trimIndent()
        )
    }
}