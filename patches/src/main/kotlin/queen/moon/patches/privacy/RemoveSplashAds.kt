package queen.moon.patches.privacy

import app.morphe.patcher.patch.bytecodePatch
import queen.moon.patches.shared.SponsoredItemFingerprint
import queen.moon.patches.shared.attachExtensionAndCompat
import queen.moon.patches.shared.installBooleanGuard

val removeSponsoredItemsPatch = bytecodePatch(
    name = "Remove sponsored items",
    description = "Filters out sponsored/ad-labeled products from search, home and recommendations.",
    default = true,
) {
    attachExtensionAndCompat()
    execute {
        SponsoredItemFingerprint.method.installBooleanGuard(
            extensionDescriptor = "Lqueen/moon/extension/PrivacyGuard;->shouldHideSponsored()Z",
            earlyReturn = "0",
        )
    }
}