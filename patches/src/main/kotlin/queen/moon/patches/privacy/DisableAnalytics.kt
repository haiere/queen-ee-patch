package queen.moon.patches.privacy

import app.morphe.patcher.patch.bytecodePatch
import queen.moon.patches.shared.AnalyticsTrackerFingerprint
import queen.moon.patches.shared.attachExtensionAndCompat
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions

val disableAnalyticsPatch = bytecodePatch(
    name = "Disable analytics",
    description = "Blocks initialization and transmission of analytics/tracking SDKs (Firebase, Crashlytics, internal trackers).",
    default = true,
) {
    attachExtensionAndCompat()
    execute {
        // Method asli bertipe void → kita cek dulu, kalau block → return-void.
        val method = AnalyticsTrackerFingerprint.method
        method.addInstructions(
            0,
            """
                invoke-static {}, Lqueen/moon/extension/PrivacyGuard;->shouldBlockAnalytics()Z
                move-result v0
                if-eqz v0, :qm_analytics_continue
                return-void
                :qm_analytics_continue
            """.trimIndent()
        )
    }
}