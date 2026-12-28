package queen.moon.patches.privacy

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.patch.booleanOption
import queen.moon.patches.shared.PromoModuleFingerprint
import queen.moon.patches.shared.attachExtensionAndCompat
import queen.moon.patches.shared.installBooleanGuard

val disablePromotionsPatch = bytecodePatch(
    name = "Disable promotions",
    description = "Hides promo modules, banners, flash sales and vouchers on home and product pages.",
    default = true,
) {
    attachExtensionAndCompat()
    execute {
        // Hook: PromoModuleFingerprint.method returns false
        PromoModuleFingerprint.method.installBooleanGuard(
            extensionDescriptor = "Lqueen/moon/extension/PrivacyGuard;->shouldHidePromotions()Z",
            earlyReturn = "0",
        )
    }
}