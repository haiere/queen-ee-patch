package queen.moon.patches.settings

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import queen.moon.patches.shared.Constants

@Suppress("unused")
val brandingPatch = patch(
    name = "Branding",
    description = "Rename app to 'Shopee Queen Moon' and change package name.",
    default = false
) {
    compatibleWith(Constants.COMPATIBILITY_SHOPEE)
    extendWith("extensions/extension.mpe")
    execute {
        Fingerprint(
            definingClass = "Landroid/content/Context;",
            name = "getString",
            returnType = "Ljava/lang/String;",
            parameters = listOf("I")
        ).method.addInstructions(0, """
            invoke-static {p1}, ${Constants.EXTENSION_SETTINGS}->getBrandedAppName(I)Ljava/lang/String;
            move-result-object v0
            return-object v0
        """)
    }
}
