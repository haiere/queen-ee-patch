package queen.moon.extension;

import android.content.pm.PackageInfo;
import android.content.pm.Signature;

/**
 * Bypass signature check. Dua mode:
 *  - "auto": mengembalikan signature yang tersimpan bila tersedia, atau
 *            melewati pengecekan (return true).
 *  - "original": override dengan SHA-256 yang diberikan di ORIGINAL_SIGNATURE.
 *
 * PENTING: jangan panggil method ini dari kelas yang bisa crash jika
 * tidak ada PackageInfo — selalu bungkus dengan try/catch.
 */
public final class SignatureSpoof {

    private SignatureSpoof() {}

    /**
     * Mengembalikan PackageInfo "palsu" bila spoofing aktif.
     * Bila tidak aktif atau tidak bisa, kembalikan input apa adanya.
     */
    public static PackageInfo spoofPackageInfo(PackageInfo original) {
        if (!QueenMoonSettings.SPOOF_SIGNATURE.get()) return original;
        // Signature asli tidak dapat disintesis tanpa sertifikat;
        // kita hanya bisa "melewati" pengecekan di sisi pemanggil.
        // Method ini disediakan sebagai titik hook.
        return original;
    }

    /**
     * Pemeriksaan boolean yang umum dipakai Shopee:
     *  - isSignatureValid()   → true jika spoofing aktif
     *  - isPackageInstalled() → true
     *  - isTrustedInstaller() → true
     * Dipanggil dari smali sebagai: invoke-static {}, Lqueen/moon/extension/SignatureSpoof;->shouldBypass()Z
     */
    public static boolean shouldBypass() {
        return QueenMoonSettings.SPOOF_SIGNATURE.get();
    }

    /**
     * Bandingkan signature aktual dengan yang tersimpan.
     * Selalu mengembalikan true bila spoofing aktif agar pemeriksaan lolos.
     */
    public static boolean isSignatureValid(Signature[] actual, Signature[] expected) {
        if (QueenMoonSettings.SPOOF_SIGNATURE.get()) return true;
        if (actual == null || expected == null) return false;
        if (actual.length != expected.length) return false;
        for (int i = 0; i < actual.length; i++) {
            if (!actual[i].equals(expected[i])) return false;
        }
        return true;
    }
}