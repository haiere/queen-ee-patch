package queen.moon.patches.privacy

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import queen.moon.patches.shared.Constants
import queen.moon.patches.shared.PopupPromoFingerprint

@Suppress("unused")
val removePromoPopupsPatch = patch(
    name = "Remove promotional popups",
    description = "Suppress promo modals, popups, and overlays on app launch.",
    default = true
) {
    compatibleWith(Constants.COMPATIBILITY_SHOPEE)

    extendWith("extensions/extension.mpe")

    execute {
        PopupPromoFingerprint.method.addInstructions(
            0,
            """
                invoke-static {}, ${Constants.EXTENSION_PROMO}->shouldShowPopup()Z
                move-result v0
                if-eqz v0, :show_popup
                return-void
                :show_popup
            """
        )
    }
}
