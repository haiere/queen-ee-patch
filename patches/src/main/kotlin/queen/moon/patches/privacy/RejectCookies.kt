package queen.moon.patches.privacy

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import queen.moon.patches.shared.Constants

@Suppress("unused")
val rejectCookiesPatch = patch(
    name = "Reject cookies",
    description = "Automatically reject cookie consent and tracking preferences.",
    default = true
) {
    compatibleWith(Constants.COMPATIBILITY_SHOPEE)

    extendWith("extensions/extension.mpe")

    execute {
        // Hook WebView cookie manager
        Fingerprint(
            definingClass = "Landroid/webkit/CookieManager;",
            name = "setAcceptCookie",
            parameters = listOf("Z")
        ).method.addInstructions(
            0,
            """
                const/4 p1, 0x0
                invoke-static {}, ${Constants.EXTENSION_PRIVACY}->rejectCookies()V
            """
        )
    }
}
