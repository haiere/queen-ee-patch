package queen.moon.patches.hide

import app.morphe.patcher.patch.bytecodePatch
import queen.moon.patches.shared.LiveEntryFingerprint
import queen.moon.patches.shared.attachExtensionAndCompat
import queen.moon.patches.shared.installBooleanGuard

val hideShopeeLivePatch = bytecodePatch(
    name = "Hide Shopee Live",
    description = "Hides Live tab, icons, banners and entry points.",
    default = true,
) {
    attachExtensionAndCompat()
    execute {
        LiveEntryFingerprint.method.installBooleanGuard(
            extensionDescriptor = "Lqueen/moon/extension/PrivacyGuard;->shouldHideLive()Z",
            earlyReturn = "0",
        )
    }
}