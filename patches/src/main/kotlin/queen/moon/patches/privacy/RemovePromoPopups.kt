package queen.moon.patches.privacy

import app.morphe.patcher.patch.bytecodePatch
import queen.moon.patches.shared.PromoPopupFingerprint
import queen.moon.patches.shared.attachExtensionAndCompat
import queen.moon.patches.shared.installBooleanGuard

val removePromoPopupsPatch = bytecodePatch(
    name = "Remove promotional popups",
    description = "Blocks promo popups, modals and overlays shown on app launch.",
    default = true,
) {
    attachExtensionAndCompat()
    execute {
        PromoPopupFingerprint.method.installBooleanGuard(
            extensionDescriptor = "Lqueen/moon/extension/PrivacyGuard;->shouldHidePromoPopups()Z",
            earlyReturn = "0",
        )
    }
}