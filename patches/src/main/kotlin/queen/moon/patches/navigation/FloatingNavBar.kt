package queen.moon.patches.navigation

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.patch.stringOption
import queen.moon.patches.shared.attachExtensionAndCompat

val floatingNavBarPatch = bytecodePatch(
    name = "Floating navigation bar",
    description = "Makes the bottom nav bar float with rounded corners, margin and transparency.",
    default = false,
) {
    attachExtensionAndCompat()

    val cornerRadius by stringOption(name = "Corner radius (dp)", default = "24")
    val margin by stringOption(name = "Margin (dp)", default = "8")
    val transparency by stringOption(name = "Transparency (%)", default = "15")

    execute {
        // Hook BottomNavigationView inflation atau layout params.
        // TODO verifikasi kelas BottomTabFragment / BottomNavView Shopee.
    }
}