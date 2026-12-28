package queen.moon.patches.privacy

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import queen.moon.patches.shared.Constants
import queen.moon.patches.shared.FirebaseAnalyticsInitFingerprint
import queen.moon.patches.shared.FirebaseLogEventFingerprint
import queen.moon.patches.shared.ShopeeTrackerFingerprint

@Suppress("unused")
val disableAnalyticsPatch = patch(
    name = "Disable analytics",
    description = "Block Firebase Analytics, Crashlytics, and Shopee internal tracking SDKs. [ACCOUNT/NETWORK: Prevents data collection]",
    default = true
) {
    compatibleWith(Constants.COMPATIBILITY_SHOPEE)

    extendWith("extensions/extension.mpe")

    execute {
        // Block Firebase Analytics initialization
        FirebaseAnalyticsInitFingerprint.method.addInstructions(
            0,
            """
                const/4 v0, 0x0
                return-object v0
            """
        )

        // Block event logging
        FirebaseLogEventFingerprint.method.addInstructions(
            0,
            """
                invoke-static {}, ${Constants.EXTENSION_PRIVACY}->blockAnalytics()Z
                move-result v0
                if-eqz v0, :allow_log
                return-void
                :allow_log
            """
        )

        // Block Shopee internal tracker
        ShopeeTrackerFingerprint.method.addInstructions(
            0,
            """
                invoke-static {}, ${Constants.EXTENSION_PRIVACY}->blockShopeeTracker()Z
                move-result v0
                if-eqz v0, :allow_track
                return-void
                :allow_track
            """
        )
    }
}
