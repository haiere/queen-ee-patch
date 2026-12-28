package queen.moon.patches.theme

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import queen.moon.patches.shared.Constants
import queen.moon.patches.shared.ForceDarkFingerprint

@Suppress("unused")
val forceDarkModePatch = patch(
    name = "Force dark mode",
    description = "Force dark theme across all screens including WebView.",
    default = false
) {
    compatibleWith(Constants.COMPATIBILITY_SHOPEE)

    extendWith("extensions/extension.mpe")

    execute {
        ForceDarkFingerprint.method.addInstructions(
            0,
            """
                const/4 p1, 0x2  # FORCE_DARK_ON
            """
        )
    }
}
