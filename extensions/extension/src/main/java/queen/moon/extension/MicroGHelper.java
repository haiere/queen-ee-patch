package queen.moon.extension;

/**
 * Helper untuk MicroG v8 (GmsCore).
 * Package target: app.morphe.android.gms
 *
 * Kelas ini menyediakan method statis yang dipanggil setelah
 * patch mengganti referensi com.google.android.gms → app.morphe.android.gms.
 */
public final class MicroGHelper {

    public static final String GMS_PACKAGE = "app.morphe.android.gms";

    private MicroGHelper() {}

    public static String getGmsPackageName() {
        return GMS_PACKAGE;
    }

    public static boolean isEnabled() {
        return QueenMoonSettings.MICROG_SUPPORT.get();
    }

    /**
     * Dipanggil saat Shopee ingin tahu apakah layanan GMS tersedia.
     * Bila MicroG aktif, kembalikan true tanpa memeriksa GoogleSettings.
     */
    public static boolean isGmsAvailable() {
        return isEnabled() || checkRealGms();
    }

    private static boolean checkRealGms() {
        try {
            Class<?> c = Class.forName("com.google.android.gms.common.GoogleApiAvailability");
            return c != null;
        } catch (Throwable t) {
            return false;
        }
    }
}