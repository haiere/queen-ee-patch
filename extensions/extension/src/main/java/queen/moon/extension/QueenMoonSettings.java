package queen.moon.extension;

import app.morphe.extension.shared.settings.BaseSettings;
import app.morphe.extension.shared.settings.BooleanSetting;
import app.morphe.extension.shared.settings.StringSetting;

/**
 * Sumber kebenaran untuk semua toggle runtime.
 * Disimpan di SharedPreferences (disediakan BaseSettings).
 * Diubah lewat halaman "Queen Moon" di Settings Shopee (SettingsPatch).
 */
public class QueenMoonSettings extends BaseSettings {

    // ── A. Privasi & pembersihan ──
    public static final BooleanSetting DISABLE_PROMOTIONS        = new BooleanSetting("qm_disable_promotions", true);
    public static final BooleanSetting DISABLE_ANALYTICS         = new BooleanSetting("qm_disable_analytics", true);
    public static final BooleanSetting REMOVE_PROMO_POPUPS       = new BooleanSetting("qm_remove_promo_popups", true);
    public static final BooleanSetting REMOVE_SPONSORED_ITEMS    = new BooleanSetting("qm_remove_sponsored_items", true);
    public static final BooleanSetting REJECT_COOKIES            = new BooleanSetting("qm_reject_cookies", true);
    public static final BooleanSetting HIDE_SEARCH_SUGGESTIONS   = new BooleanSetting("qm_hide_search_suggestions", false);

    // ── B. Sembunyikan fitur ──
    public static final BooleanSetting HIDE_SHOPEE_LIVE          = new BooleanSetting("qm_hide_shopee_live", true);
    public static final BooleanSetting HIDE_SHOPEE_VIDEO         = new BooleanSetting("qm_hide_shopee_video", true);

    // ── C. Kompatibilitas ──
    public static final BooleanSetting MICROG_SUPPORT            = new BooleanSetting("qm_microg_support", false);
    public static final BooleanSetting SPOOF_SIGNATURE           = new BooleanSetting("qm_spoof_signature", true);
    public static final StringSetting  ORIGINAL_SIGNATURE        = new StringSetting ("qm_original_signature", "");

    // ── D. Kustomisasi UI ──
    public static final BooleanSetting FORCE_DARK_MODE           = new BooleanSetting("qm_force_dark_mode", false);
    public static final StringSetting  ACCENT_COLOR              = new StringSetting ("qm_accent_color", "#EE4D2D");
    public static final StringSetting  DARK_BG_COLOR             = new StringSetting ("qm_dark_bg_color", "#121212");
    public static final BooleanSetting AMOLED_BLACK              = new BooleanSetting("qm_amoled_black", false);
    public static final StringSetting  TEXT_COLOR                = new StringSetting ("qm_text_color", "#FFFFFF");
    public static final StringSetting  STATUS_BAR_COLOR          = new StringSetting ("qm_status_bar_color", "#000000");
    public static final StringSetting  NAV_BAR_COLOR             = new StringSetting ("qm_nav_bar_color", "#000000");

    public static final BooleanSetting CUSTOM_HOME_ENABLED       = new BooleanSetting("qm_custom_home_enabled", false);
    public static final StringSetting  CUSTOM_HOME_TAB           = new StringSetting ("qm_custom_home_tab", "home");
    public static final BooleanSetting FLOATING_NAV_BAR          = new BooleanSetting("qm_floating_nav_bar", false);
    public static final StringSetting  FLOATING_NAV_RADIUS       = new StringSetting ("qm_floating_nav_radius", "24");
    public static final StringSetting  FLOATING_NAV_MARGIN       = new StringSetting ("qm_floating_nav_margin", "8");
    public static final StringSetting  FLOATING_NAV_TRANSPARENCY = new StringSetting ("qm_floating_nav_transparency", "15");
    public static final BooleanSetting DIRECT_COINS_NAV          = new BooleanSetting("qm_direct_coins_nav", false);

    // ── E. Otomatisasi (SEMUA default false) ──
    public static final BooleanSetting AUTO_CHECK_IN             = new BooleanSetting("qm_auto_check_in", false);
    public static final BooleanSetting DAILY_GIFT_QUEUE          = new BooleanSetting("qm_daily_gift_queue", false);
    public static final BooleanSetting AUTO_FARM                 = new BooleanSetting("qm_auto_farm", false);
    public static final BooleanSetting FARM_WATERING             = new BooleanSetting("qm_farm_watering", false);
    public static final BooleanSetting AUTO_TAP                  = new BooleanSetting("qm_auto_tap", false);

    // ── F. Tambahan ──
    public static final BooleanSetting DISABLE_FORCE_UPDATE      = new BooleanSetting("qm_disable_force_update", true);
    public static final BooleanSetting REMOVE_SPLASH_ADS         = new BooleanSetting("qm_remove_splash_ads", true);
    public static final BooleanSetting REMOVE_OPEN_IN_APP        = new BooleanSetting("qm_remove_open_in_app", true);
    public static final BooleanSetting FASTER_ANIMATIONS         = new BooleanSetting("qm_faster_animations", false);
}