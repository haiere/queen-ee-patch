package queen.moon.patches.privacy

import app.morphe.patcher.patch.bytecodePatch
import queen.moon.patches.shared.SearchSuggestionsFingerprint
import queen.moon.patches.shared.attachExtensionAndCompat
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions

val hideSearchSuggestionsPatch = bytecodePatch(
    name = "Hide search suggestions",
    description = "Hides suggestion, trending and recommendation history while typing in search.",
    default = false,
) {
    attachExtensionAndCompat()
    execute {
        // Return emptyList() bila hook aktif
        val method = SearchSuggestionsFingerprint.method
        method.addInstructions(
            0,
            """
                invoke-static {}, Lqueen/moon/extension/PrivacyGuard;->shouldHideSearchSuggestions()Z
                move-result v0
                if-eqz v0, :qm_search_continue
                new-instance v0, Ljava/util/ArrayList;
                invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V
                return-object v0
                :qm_search_continue
            """.trimIndent()
        )
    }
}