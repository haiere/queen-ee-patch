package queen.moon.patches.hide

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import queen.moon.patches.shared.Constants
import queen.moon.patches.shared.ShopeeLiveTabFingerprint

@Suppress("unused")
val hideShopeeLivePatch = patch(
    name = "Hide Shopee Live",
    description = "Hide Shopee Live tab, icons, banners, and all live streaming entries.",
    default = false
) {
    compatibleWith(Constants.COMPATIBILITY_SHOPEE)

    extendWith("extensions/extension.mpe")

    execute {
        ShopeeLiveTabFingerprint.method.addInstructions(
            0,
            """
                invoke-static {}, ${Constants.EXTENSION_PROMO}->hideLiveTab()Z
                move-result v0
                if-eqz v0, :show_live
                const/16 v0, 0x8
                return v0
                :show_live
            """
        )
    }
}
