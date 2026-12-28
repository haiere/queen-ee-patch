package queen.moon.patches.theme

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.patch.stringOption
import app.morphe.patcher.patch.booleanOption
import queen.moon.patches.shared.attachExtensionAndCompat

val themeCustomizationPatch = bytecodePatch(
    name = "Theme customization",
    description = "Sets accent, dark background (true black/AMOLED/gray), text and system bar colors via hex input.",
    default = false,
) {
    attachExtensionAndCompat()

    val accentColor by stringOption(name = "Accent color", default = "#EE4D2D")
    val darkBg by stringOption(name = "Dark background", default = "#121212")
    val amoled by booleanOption(name = "AMOLED true black", default = false)
    val textColor by stringOption(name = "Text color", default = "#FFFFFF")
    val statusBarColor by stringOption(name = "Status bar color", default = "#000000")
    val navBarColor by stringOption(name = "Navigation bar color", default = "#000000")

    execute {
        // Terapkan via extension: ThemeEngine.getAccentColor() dsb.
        // Hook di Application.onCreate untuk apply style:
        //    Resources.Theme.applyStyle(...)
        // Detail: perlu referensi resource ID dari resourcePatch.
        // TODO implementasi setelah resourcePatch tersedia.
    }
}