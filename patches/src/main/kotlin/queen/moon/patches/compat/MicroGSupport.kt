package queen.moon.patches.compat

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import queen.moon.patches.shared.Constants

@Suppress("unused")
val microGSupportPatch = patch(
    name = "MicroG v8 support",
    description = "Enable Google account login and notifications via MicroG GmsCore v8. [ACCOUNT: Required for Google login]",
    default = false
) {
    compatibleWith(Constants.COMPATIBILITY_SHOPEE)

    extendWith("extensions/extension.mpe")

    execute {
        // Hook GoogleApiAvailability check
        Fingerprint(
            definingClass = "Lcom/google/android/gms/common/GoogleApiAvailability;",
            name = "isGooglePlayServicesAvailable",
            returnType = "I"
        ).method.addInstructions(
            0,
            """
                invoke-static {}, ${Constants.EXTENSION_MICROG}->isGmsAvailable()Z
                move-result v0
                if-eqz v0, :gms_unavailable
                const/4 v0, 0x0
                return v0
                :gms_unavailable
            """
        )

        // Hook package name check for GMS
        Fingerprint(
            definingClass = "Landroid/content/Context;",
            name = "getPackageName",
            returnType = "Ljava/lang/String;"
        ).method.addInstructions(
            0,
            """
                invoke-static {}, ${Constants.EXTENSION_MICROG}->getGmsPackageName()Ljava/lang/String;
                move-result-object v0
                return-object v0
            """
        )
    }
}
