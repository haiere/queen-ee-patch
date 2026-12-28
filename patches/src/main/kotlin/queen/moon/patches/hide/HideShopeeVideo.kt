package queen.moon.patches.hide

import app.morphe.patcher.patch.bytecodePatch
import queen.moon.patches.shared.VideoEntryFingerprint
import queen.moon.patches.shared.attachExtensionAndCompat
import queen.moon.patches.shared.installBooleanGuard

val hideShopeeVideoPatch = bytecodePatch(
    name = "Hide Shopee Video",
    description = "Hides Video tab, icons and feed.",
    default = true,
) {
    attachExtensionAndCompat()
    execute {
        VideoEntryFingerprint.method.installBooleanGuard(
            extensionDescriptor = "Lqueen/moon/extension/PrivacyGuard;->shouldHideVideo()Z",
            earlyReturn = "0",
        )
    }
}