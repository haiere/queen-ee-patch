package queen.moon.patches.privacy

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import queen.moon.patches.shared.Constants

@Suppress("unused")
val hideSearchSuggestionsPatch = patch(
    name = "Hide search suggestions",
    description = "Hide trending searches, recommended suggestions, and search history while typing.",
    default = false
) {
    compatibleWith(Constants.COMPATIBILITY_SHOPEE)

    extendWith("extensions/extension.mpe")

    execute {
        // Hook SearchView suggestion adapter
        Fingerprint(
            definingClass = ":com/shopee/",
            name = "getSuggestions",
            returnType = "Landroid/database/Cursor;"
        ).method.addInstructions(
            0,
            """
                invoke-static {}, ${Constants.EXTENSION_PRIVACY}->hideSearchSuggestions()Z
                move-result v0
                if-eqz v0, :show_suggestions
                const/4 v0, 0x0
                return-object v0
                :show_suggestions
            """
        )
    }
}
