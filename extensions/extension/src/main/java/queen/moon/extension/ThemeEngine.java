package queen.moon.extension;

import android.app.Activity;
import android.graphics.Color;

public class ThemeEngine {
    public static void applyCustomTheme(Activity activity) {
        String accent = QueenMoonSettings.getString("accent_color", "#EE4D2D");
        String bg = QueenMoonSettings.getString("bg_color", "#000000");
        // Apply colors to views
    }

    public static int parseColor(String hex) {
        try {
            return Color.parseColor(hex);
        } catch (Exception e) {
            return Color.BLACK;
        }
    }
}
