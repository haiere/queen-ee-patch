package queen.moon.patches.automation

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import queen.moon.patches.shared.Constants

@Suppress("unused")
val autoCheckInPatch = patch(
    name = "Auto daily check-in",
    description = "Automatically perform daily check-in. [WARNING: May violate Shopee ToS] [ACCOUNT: Uses your account]",
    default = false
) {
    compatibleWith(Constants.COMPATIBILITY_SHOPEE)

    extendWith("extensions/extension.mpe")

    execute {
        Fingerprint(
            definingClass = ":com/shopee/",
            name = "performCheckIn",
            returnType = "V"
        ).method.addInstructions(
            0,
            """
                invoke-static {}, ${Constants.EXTENSION_AUTO}->shouldAutoCheckIn()Z
                move-result v0
                if-eqz v0, :skip
                return-void
                :skip
            """
        )
    }
}
