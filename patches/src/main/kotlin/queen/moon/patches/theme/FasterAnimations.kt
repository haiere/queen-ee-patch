package queen.moon.patches.theme

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import queen.moon.patches.shared.ApplicationOnCreateFingerprint
import queen.moon.patches.shared.ApplicationOnCreateFingerprintBr
import queen.moon.patches.shared.attachExtensionAndCompat

val fasterAnimationsPatch = bytecodePatch(
    name = "Faster animations",
    description = "Reduces animation duration scale for a snappier UI.",
    default = false,
) {
    attachExtensionAndCompat()
    execute {
        val targets = listOf(
            ApplicationOnCreateFingerprint,
            ApplicationOnCreateFingerprintBr,
        )
        targets.forEach { fp ->
            runCatching {
                fp.method.addInstructions(
                    0,
                    "invoke-static {}, Lqueen/moon/extension/ThemeEngine;->applyAnimationScale()V"
                )
            }
        }
    }
}