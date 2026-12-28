package queen.moon.patches.privacy

import app.morphe.patcher.patch.bytecodePatch
import queen.moon.patches.shared.CookieConsentFingerprint
import queen.moon.patches.shared.attachExtensionAndCompat
import queen.moon.patches.shared.installBooleanGuard

val rejectCookiesPatch = bytecodePatch(
    name = "Reject cookies",
    description = "Automatically rejects cookie/tracking consent.",
    default = true,
) {
    attachExtensionAndCompat()
    execute {
        CookieConsentFingerprint.method.installBooleanGuard(
            extensionDescriptor = "Lqueen/moon/extension/PrivacyGuard;->shouldRejectCookies()Z",
            earlyReturn = "0",
        )
    }
}