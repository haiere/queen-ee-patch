package queen.moon.patches.privacy

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import queen.moon.patches.shared.Constants
import queen.moon.patches.shared.PromoBannerFingerprint

@Suppress("unused")
val disablePromotionsPatch = patch(
    name = "Disable promotions",
    description = "Remove promotional banners, flash sale modules, and voucher promos from home and product pages.",
    default = true
) {
    compatibleWith(Constants.COMPATIBILITY_SHOPEE)

    extendWith("extensions/extension.mpe")

    execute {
        PromoBannerFingerprint.method.addInstructions(
            0,
            """
                invoke-static {}, ${Constants.EXTENSION_PROMO}->shouldShowPromo()Z
                move-result v0
                if-eqz v0, :show_promo
                return-void
                :show_promo
            """
        )
    }
}
