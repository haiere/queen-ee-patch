package queen.moon.extension;

/**
 * Titik masuk tunggal untuk hook privasi/filter.
 * Dipanggil dari bytecode Shopee lewat instruksi invoke-static.
 * Semua method harus thread-safe dan tidak melempar exception.
 */
public final class PrivacyGuard {

    private PrivacyGuard() {}

    public static boolean shouldBlockAnalytics() {
        return QueenMoonSettings.DISABLE_ANALYTICS.get();
    }

    public static boolean shouldHidePromotions() {
        return QueenMoonSettings.DISABLE_PROMOTIONS.get();
    }

    public static boolean shouldHidePromoPopups() {
        return QueenMoonSettings.REMOVE_PROMO_POPUPS.get();
    }

    public static boolean shouldHideSponsored() {
        return QueenMoonSettings.REMOVE_SPONSORED_ITEMS.get();
    }

    public static boolean shouldRejectCookies() {
        return QueenMoonSettings.REJECT_COOKIES.get();
    }

    public static boolean shouldHideSearchSuggestions() {
        return QueenMoonSettings.HIDE_SEARCH_SUGGESTIONS.get();
    }

    public static boolean shouldHideLive() {
        return QueenMoonSettings.HIDE_SHOPEE_LIVE.get();
    }

    public static boolean shouldHideVideo() {
        return QueenMoonSettings.HIDE_SHOPEE_VIDEO.get();
    }

    public static boolean shouldDisableForceUpdate() {
        return QueenMoonSettings.DISABLE_FORCE_UPDATE.get();
    }

    public static boolean shouldRemoveSplashAds() {
        return QueenMoonSettings.REMOVE_SPLASH_ADS.get();
    }

    public static boolean shouldRemoveOpenInApp() {
        return QueenMoonSettings.REMOVE_OPEN_IN_APP.get();
    }
}