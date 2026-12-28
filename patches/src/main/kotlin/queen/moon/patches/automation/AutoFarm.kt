package queen.moon.patches.automation

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import queen.moon.patches.shared.ShopeeMainActivityOnResumeFingerprint
import queen.moon.patches.shared.attachExtensionAndCompat

val autoFarmPatch = bytecodePatch(
    name = "Farm harvest automation",
    description = "Automatically harvests crops in Shopee Farm. WARNING: may violate Shopee ToS; use at your own risk.",
    default = false,
) {
    attachExtensionAndCompat()
    execute {
        val method = ShopeeMainActivityOnResumeFingerprint.method
        method.addInstructions(
            0,
            """
                invoke-static {}, Lqueen/moon/extension/AutoTasker;->triggerFarmHarvestFromHook()V
            """.trimIndent()
        )
    }
}