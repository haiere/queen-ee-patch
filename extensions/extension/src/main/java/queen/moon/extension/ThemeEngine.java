package queen.moon.extension;

import android.graphics.Color;

/**
 * Helper warna. Parsing hex aman; fallback ke default jika invalid.
 */
public final class ThemeEngine {

    private ThemeEngine() {}

    public static int getAccentColor() {
        return parseHex(QueenMoonSettings.ACCENT_COLOR.get(), 0xFFEE4D2D);
    }

    public static int getDarkBackground() {
        if (QueenMoonSettings.AMOLED_BLACK.get()) return Color.BLACK;
        return parseHex(QueenMoonSettings.DARK_BG_COLOR.get(), 0xFF121212);
    }

    public static int getTextColor() {
        return parseHex(QueenMoonSettings.TEXT_COLOR.get(), 0xFFFFFFFF);
    }

    public static int getStatusBarColor() {
        return parseHex(QueenMoonSettings.STATUS_BAR_COLOR.get(), 0xFF000000);
    }

    public static int getNavBarColor() {
        return parseHex(QueenMoonSettings.NAV_BAR_COLOR.get(), 0xFF000000);
    }

    public static boolean isDarkModeEnabled() {
        return QueenMoonSettings.FORCE_DARK_MODE.get();
    }

    private static int parseHex(String hex, int fallback) {
        if (hex == null) return fallback;
        try {
            String s = hex.trim();
            if (!s.startsWith("#")) s = "#" + s;
            return Color.parseColor(s);
        } catch (Throwable t) {
            return fallback;
        }
    }
  
}

/**
 * Menerapkan skala animasi global 0.5x bila FASTER_ANIMATIONS aktif.
 * Dipanggil dari Application.onCreate (via hook).
 *
 * - API 24–30: ValueAnimator.setDurationScale(float) static.
 * - API 31+:   method yang sama masih ada tetapi @hide; reflection tetap berfungsi
 *              karena dipanggil di proses aplikasi sendiri.
 * - Jika reflection gagal (OEM memblokir), method no-op — tidak crash.
 *
 * PENTING: aman dipanggil berkali-kali; nilainya idempoten.
 */
public static void applyAnimationScale() {
    if (!QueenMoonSettings.FASTER_ANIMATIONS.get()) return;
    try {
        Class<?> v = Class.forName("android.animation.ValueAnimator");
        java.lang.reflect.Method m =
            v.getDeclaredMethod("setDurationScale", float.class);
        m.setAccessible(true);
        m.invoke(null, 0.5f);
    } catch (Throwable ignored) {
        // Reflection diblokir OEM → biarkan animasi default.
    }
}