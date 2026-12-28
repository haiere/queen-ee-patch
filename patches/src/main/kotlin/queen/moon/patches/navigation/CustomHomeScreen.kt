package queen.moon.patches.navigation

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.patch.stringOption
import queen.moon.patches.shared.attachExtensionAndCompat

val customHomeScreenPatch = bytecodePatch(
    name = "Custom home screen",
    description = "Sets the initial tab on app launch and controls which home modules are shown.",
    default = false,
) {
    attachExtensionAndCompat()

    val initialTab by stringOption(
        name = "Initial tab",
        description = "Tab yang dibuka saat aplikasi pertama kali terbuka.",
        default = "home",
        values = mapOf(
            "Home" to "home",
            "Feed" to "feed",
            "Mall" to "mall",
            "Notifications" to "notifications",
            "Me" to "me",
        ),
    )
    val homeModules by stringOption(
        name = "Home modules (comma-separated)",
        description = "Daftar modul beranda yang ditampilkan. 'all' = biarkan default.",
        default = "all",
    )

    execute {
        // Hook MainActivity.onCreate → override tab index.
        // TODO verifikasi enum tab Shopee (biasanya di BottomTabConfig).
    }
}