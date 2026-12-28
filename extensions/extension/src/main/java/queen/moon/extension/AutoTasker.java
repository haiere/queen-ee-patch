package queen.moon.extension;

import android.os.Handler;
import android.os.Looper;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Orkestrator otomatisasi Queen Moon.
 *
 * Semua task dijalankan dengan:
 *   - delay acak 5–35 detik sebelum aksi
 *   - rate limit minimum 60 detik antar aksi pada sesi yang sama
 *   - hanya dipicu dari main thread (onResume Activity)
 *   - dicek dulu terhadap QueenMoonSettings toggle masing-masing
 *
 * PERINGATAN:
 *   Aktifkan hanya jika Anda memahami risiko pelanggaran ToS Shopee.
 *   Gunakan toggle di halaman "Queen Moon" untuk mengaktifkan/menonaktifkan
 *   per jenis otomatisasi. Semua toggle default = false.
 *
 * API dibagi dua:
 *   - `triggerXFromHook()` — dipanggil langsung dari smali (hook onResume).
 *     Tidak menerima argumen agar bisa dipanggil dari instruksi invoke-static
 *     tanpa synthetic class / Runnable.
 *   - `scheduleX(Runnable)` — API opsional untuk pemakaian lanjutan dari
 *     kode extension lain (mis. handler yang sudah punya Runnable).
 */
public final class AutoTasker {

    private static final Random RANDOM = new Random();
    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private static final AtomicLong LAST_RUN_MS = new AtomicLong(0L);

    /** Jeda minimum antar aksi otomatisasi dalam milidetik. */
    private static final long MIN_GAP_MS = 60_000L;

    private AutoTasker() {}

    // ─────────────────────────────────────────────────────────────
    // 1. API dari smali — dipanggil dengan invoke-static {} (tanpa argumen)
    // ─────────────────────────────────────────────────────────────

    public static void triggerCheckInFromHook() {
        if (!QueenMoonSettings.AUTO_CHECK_IN.get()) return;
        scheduleInternal(AutoTasker::doCheckIn);
    }

    public static void triggerDailyGiftFromHook() {
        if (!QueenMoonSettings.DAILY_GIFT_QUEUE.get()) return;
        scheduleInternal(AutoTasker::doDailyGift);
    }

    public static void triggerFarmHarvestFromHook() {
        if (!QueenMoonSettings.AUTO_FARM.get()) return;
        scheduleInternal(AutoTasker::doFarmHarvest);
    }

    public static void triggerFarmWateringFromHook() {
        if (!QueenMoonSettings.FARM_WATERING.get()) return;
        scheduleInternal(AutoTasker::doFarmWatering);
    }

    public static void triggerAutoTapFromHook() {
        if (!QueenMoonSettings.AUTO_TAP.get()) return;
        scheduleInternal(AutoTasker::doAutoTap);
    }

    // ─────────────────────────────────────────────────────────────
    // 2. API lanjutan — Runnable dari kode extension lain
    // ─────────────────────────────────────────────────────────────

    public static void scheduleCheckIn(Runnable action) {
        if (!QueenMoonSettings.AUTO_CHECK_IN.get()) return;
        scheduleInternal(action);
    }

    public static void scheduleDailyGift(Runnable action) {
        if (!QueenMoonSettings.DAILY_GIFT_QUEUE.get()) return;
        scheduleInternal(action);
    }

    public static void scheduleFarmHarvest(Runnable action) {
        if (!QueenMoonSettings.AUTO_FARM.get()) return;
        scheduleInternal(action);
    }

    public static void scheduleFarmWatering(Runnable action) {
        if (!QueenMoonSettings.FARM_WATERING.get()) return;
        scheduleInternal(action);
    }

    public static void scheduleAutoTap(Runnable action) {
        if (!QueenMoonSettings.AUTO_TAP.get()) return;
        scheduleInternal(action);
    }

    // ─────────────────────────────────────────────────────────────
    // 3. Internal
    // ─────────────────────────────────────────────────────────────

    /**
     * Penjadwal internal: delay acak + rate limit.
     * Tidak melempar exception; kegagalan aksi hanya diabaikan.
     */
    private static void scheduleInternal(Runnable action) {
        if (action == null) return;
        long now = System.currentTimeMillis();
        if (now - LAST_RUN_MS.get() < MIN_GAP_MS) return;
        LAST_RUN_MS.set(now);
        int delay = 5_000 + RANDOM.nextInt(30_000);
        MAIN.postDelayed(() -> {
            try {
                action.run();
            } catch (Throwable ignored) {
                // Jangan crash proses Shopee karena otomatisasi gagal.
            }
        }, delay);
    }

    // ─────────────────────────────────────────────────────────────
    // 4. Aksi aktual — placeholder yang harus diisi setelah smali tersedia
    // ─────────────────────────────────────────────────────────────
    //
    // Karena extension tidak dapat meng-import kelas Shopee secara statis,
    // aksi dilakukan lewat reflection dengan nama kelas dari jadx.
    // Placeholder di bawah sengaja no-op agar compile & runtime aman
    // sebelum smali diverifikasi.

    private static void doCheckIn() {
        try {
            // TODO verifikasi nama kelas/method check-in di jadx.
            // Contoh pola:
            //   Class<?> c = Class.forName("com.shopee.app.checkin.CheckInManager");
            //   Method m = c.getMethod("performCheckIn");
            //   m.invoke(null);
        } catch (Throwable ignored) {}
    }

    private static void doDailyGift() {
        try {
            // TODO verifikasi.
        } catch (Throwable ignored) {}
    }

    private static void doFarmHarvest() {
        try {
            // TODO verifikasi.
        } catch (Throwable ignored) {}
    }

    private static void doFarmWatering() {
        try {
            // TODO verifikasi.
        } catch (Throwable ignored) {}
    }

    private static void doAutoTap() {
        try {
            // TODO verifikasi.
        } catch (Throwable ignored) {}
    }
}