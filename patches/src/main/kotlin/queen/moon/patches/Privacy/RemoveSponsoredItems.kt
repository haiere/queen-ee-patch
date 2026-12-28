package queen.moon.patches.privacy

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import queen.moon.patches.shared.Constants
import queen.moon.patches.shared.SponsoredLabelFingerprint

@Suppress("unused")
val removeSponsoredItemsPatch = patch(
    name = "Remove sponsored items",
    description = "Filter out ads and sponsored products from search results, home feed, and recommendations.",
    default = true
) {
    compatibleWith(Constants.COMPATIBILITY_SHOPEE)

    extendWith("extensions/extension.mpe")

    execute {
        SponsoredLabelFingerprint.method.addInstructions(
            0,
            """
                invoke-static {}, ${Constants.EXTENSION_PROMO}->isSponsoredBlocked()Z
                move-result v0
                if-eqz v0, :allow_item
                const/4 v0, 0x0
                return v0
                :allow_item
            """
        )
    }
}
