package queen.moon.patches.theme

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import queen.moon.patches.shared.Constants

@Suppress("unused")
val themeCustomizationPatch = patch(
    name = "Theme customization",
    description = "Customize accent color, background (AMOLED/gray), text color, and status bar color.",
    default = false,
    options = listOf(
        app.morphe.patcher.patch.Option(
            key = "accent_color",
            default = "#EE4D2D",
            title = "Accent color (hex)",
            description = "e.g., #EE4D2D"
        ),
        app.morphe.patcher.patch.Option(
            key = "bg_color",
            default = "#000000",
            title = "Background color (hex)",
            description = "Use #000000 for true black AMOLED"
        ),
        app.morphe.patcher.patch.Option(
            key = "text_color",
            default = "#FFFFFF",
            title = "Text color (hex)"
        )
    )
) {
    compatibleWith(Constants.COMPATIBILITY_SHOPEE)

    extendWith("extensions/extension.mpe")

    execute {
        // Hook Activity onCreate to apply theme
        Fingerprint(
            definingClass = "Landroid/app/Activity;",
            name = "onCreate",
            parameters = listOf("Landroid/os/Bundle;")
        ).method.addInstructions(
            0,
            """
                invoke-static {p0}, ${Constants.EXTENSION_THEME}->applyCustomTheme(Landroid/app/Activity;)V
            """
        )
    }
}
