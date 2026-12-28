package queen.moon.extension;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

public class QueenMoonSettings {
    private static final String PREFS_NAME = "queen_moon_settings";
    private static Context appContext;

    public static void init(Context ctx) {
        appContext = ctx.getApplicationContext();
    }

    public static SharedPreferences getPrefs() {
        if (appContext == null) return null;
        return appContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public static boolean getBoolean(String key, boolean def) {
        SharedPreferences prefs = getPrefs();
        return prefs != null ? prefs.getBoolean(key, def) : def;
    }

    public static String getString(String key, String def) {
        SharedPreferences prefs = getPrefs();
        return prefs != null ? prefs.getString(key, def) : def;
    }

    public static void injectSettingsMenu(Activity activity) {
        // Inflate Queen Moon settings fragment into Shopee settings
        // Implementation depends on Shopee settings activity structure
    }

    public static String getBrandedAppName(int resId) {
        return getString("app_name", "Shopee Queen Moon");
    }
}
