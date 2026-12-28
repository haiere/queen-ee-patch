package queen.moon.extension;

import java.util.ArrayList;
import java.util.List;

/**
 * Helper filter untuk list produk / modul promo.
 * Dipanggil dari adapter di smali: filter(List<Object>) → List<Object>.
 */
public final class PromoBlocker {

    private PromoBlocker() {}

    /**
     * Filter generik. Mengembalikan list baru tanpa item yang ditandai ads.
     * `isAdFunction` tidak dipakai; sebagai gantinya kita memakai penanda
     * yang diteruskan lewat `flags` (mis. boolean[] sejajar).
     * Karena tipe item Shopee bervariasi antar region, gunakan reflection ringan.
     */
    public static List<Object> filterSponsored(List<Object> input, List<Object> flags) {
        if (!QueenMoonSettings.REMOVE_SPONSORED_ITEMS.get() || input == null) {
            return input;
        }
        List<Object> out = new ArrayList<>(input.size());
        for (int i = 0; i < input.size(); i++) {
            boolean isAd = flags != null && i < flags.size() && Boolean.TRUE.equals(flags.get(i));
            if (!isAd) out.add(input.get(i));
        }
        return out;
    }

    /**
     * Cek cepat untuk model item (mis. "isAds" atau "isSponsored").
     * Dipakai bila adapter punya method boolean sendiri.
     */
    public static boolean suppressItem(Object item) {
        if (item == null || !QueenMoonSettings.REMOVE_SPONSORED_ITEMS.get()) return false;
        try {
            Class<?> c = item.getClass();
            for (String name : new String[]{"isAd", "isAds", "isSponsored", "is_ad"}) {
                try {
                    java.lang.reflect.Method m = c.getMethod(name);
                    Object r = m.invoke(item);
                    if (Boolean.TRUE.equals(r)) return true;
                } catch (NoSuchMethodException ignored) {}
            }
        } catch (Throwable ignored) {}
        return false;
    }
}