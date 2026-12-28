package queen.moon.patches.compat

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import queen.moon.patches.shared.Constants
import queen.moon.patches.shared.PackageManagerGetSignatureFingerprint

@Suppress("unused")
val spoofSignaturePatch = patch(
    name = "Spoof signature",
    description = "Bypass APK signature verification to run patched app. [SECURITY: Use with caution]",
    default = true,
    options = listOf(
        app.morphe.patcher.patch.Option(
            key = "original_signature",
            default = "",
            title = "Original signature SHA-256",
            description = "Hex-encoded SHA-256 of the original APK signature"
        )
    )
) {
    compatibleWith(Constants.COMPATIBILITY_SHOPEE)

    extendWith("extensions/extension.mpe")

    execute {
        PackageManagerGetSignatureFingerprint.method.addInstructions(
            0,
            """
                invoke-static {}, ${Constants.EXTENSION_SPOOF}->getOriginalSignature()[Landroid/content/pm/Signature;
                move-result-object v0
                return-object v0
            """
        )
    }
}
