package queen.moon.patches.settings

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import queen.moon.patches.shared.Constants

@Suppress("unused")
val settingsPatch = patch(
    name = "Queen Moon settings",
    description = "Add 'Queen Moon' settings page inside Shopee for runtime toggle control.",
    default = true
) {
    compatibleWith(Constants.COMPATIBILITY_SHOPEE)

    extendWith("extensions/extension.mpe")

    execute {
        // Hook into Shopee settings activity
        Fingerprint(
            definingClass = ":com/shopee/",
            name = "onCreate",
            parameters = listOf("Landroid/os/Bundle;")
        ).method.addInstructions(
            0,
            """
                invoke-static {p0}, ${Constants.EXTENSION_SETTINGS}->injectSettingsMenu(Landroid/app/Activity;)V
            """
        )
    }
}
