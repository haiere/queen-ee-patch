package queen.moon.patches

import app.morphe.patcher.patch.Patch
import queen.moon.patches.automation.*
import queen.moon.patches.compat.*
import queen.moon.patches.hide.*
import queen.moon.patches.navigation.*
import queen.moon.patches.privacy.*
import queen.moon.patches.settings.*
import queen.moon.patches.theme.*

@Suppress("unused")
val patches: Set<Patch> = setOf(
    disablePromotionsPatch,
    disableAnalyticsPatch,
    removePromoPopupsPatch,
    removeSponsoredItemsPatch,
    rejectCookiesPatch,
    hideSearchSuggestionsPatch,
    disableForceUpdatePatch,        // ← baru
    removeSplashAdsPatch,           // ← baru
    removeOpenInAppBannerPatch,     // ← baru
    hideShopeeLivePatch,
    hideShopeeVideoPatch,
    microGSupportPatch,
    spoofSignaturePatch,
    forceDarkModePatch,
    themeCustomizationPatch,
    fasterAnimationsPatch,          // ← baru
    customHomeScreenPatch,
    floatingNavBarPatch,
    directCoinsNavPatch,
    autoCheckInPatch,
    dailyGiftQueuePatch,
    autoFarmPatch,
    farmWateringPatch,
    autoTapPatch,
    settingsPatch,
    brandingPatch,
) 
