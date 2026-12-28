package queen.moon.extension;

public class PromoBlocker {
    public static boolean shouldShowPromo() {
        return !QueenMoonSettings.getBoolean("disable_promotions", true);
    }

    public static boolean shouldShowPopup() {
        return !QueenMoonSettings.getBoolean("remove_popups", true);
    }

    public static boolean isSponsoredBlocked() {
        return QueenMoonSettings.getBoolean("remove_sponsored", true);
    }

    public static boolean hideLiveTab() {
        return QueenMoonSettings.getBoolean("hide_live", false);
    }

    public static boolean hideVideoTab() {
        return QueenMoonSettings.getBoolean("hide_video", false);
    }
}
