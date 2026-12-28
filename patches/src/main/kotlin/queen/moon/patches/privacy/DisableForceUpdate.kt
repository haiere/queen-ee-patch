package queen.moon.patches.privacy

import app.morphe.patcher.patch.bytecodePatch
import queen.moon.patches.shared.ForceUpdateFingerprint
import queen.moon.patches.shared.attachExtensionAndCompat
import queen.moon.patches.shared.installBooleanGuard

val disableForceUpdatePatch = bytecodePatch(
    name = "Disable force update",
    description = "Bypasses in-app update prompt and legacy update gate.",
    default = true,
) {
    attachExtensionAndCompat()
    execute {
        // ForceUpdateFingerprint.method: boolean yang menentukan apakah update wajib.
        // Bila hook aktif (shouldDisableForceUpdate() == true), paksa return false.
        ForceUpdateFingerprint.method.installBooleanGuard(
            extensionDescriptor = "Lqueen/moon/extension/PrivacyGuard;->shouldDisableForceUpdate()Z",
            earlyReturn = "0",
        )
    }
}