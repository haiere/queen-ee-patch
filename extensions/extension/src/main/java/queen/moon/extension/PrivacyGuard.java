package queen.moon.extension;

public class PrivacyGuard {
    public static boolean blockAnalytics() {
        return QueenMoonSettings.getBoolean("block_analytics", true);
    }

    public static boolean blockShopeeTracker() {
        return QueenMoonSettings.getBoolean("block_shopee_tracker", true);
    }

    public static void rejectCookies() {
        // Set all cookie preferences to rejected
    }

    public static boolean hideSearchSuggestions() {
        return QueenMoonSettings.getBoolean("hide_search_suggestions", false);
    }
}
