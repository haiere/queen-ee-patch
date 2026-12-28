package queen.moon.patches.shared

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.patch.AccessFlags

/**
 * Kumpulan fingerprint bersama untuk semua patch Queen Moon.
 *
 * ⚠️ PENTING ⚠️
 * Semua fingerprint di file ini adalah KERANGKA yang belum diverifikasi.
 * Nama kelas, method, dan string penanda HARUS disesuaikan dengan output jadx
 * dari APK Shopee yang Anda targetkan. Strategi:
 *
 *  1. Jalankan `jadx -d out shopee.apk` (region ID dulu).
 *  2. Cari kelas yang cocok dengan pola `strings` di bawah (grep hasil jadx).
 *  3. Ganti `classFingerprint`/`strings` dengan nilai aktual.
 *  4. Ulangi untuk region VN/MY/PH/BR. Jika nama kelas berbeda, buat varian
 *     `...FingerprintBr`, `...FingerprintVn`, dst., lalu gunakan pola
 *     `targets.forEach { runCatching { ... } }` di patch (lihat FasterAnimations.kt).
 *
 * Catatan: `Fingerprint` Morphe mencocokkan berdasarkan kombinasi
 * returnType + parameters + accessFlags + (opsional) strings.
 * `strings` adalah daftar string yang HARUS muncul di method (biasanya
 * log tag, error message, atau konstanta). Semakin spesifik semakin tahan
 * terhadap perubahan versi, tetapi semakin mudah gagal jika Shopee
 * mengubah string tsb.
 */

// ─────────────────────────────────────────────────────────────────────
// A. Privasi & Pembersihan
// ─────────────────────────────────────────────────────────────────────

/**
 * Modul promosi — dipakai [DisablePromotions].
 * Target: method boolean `isEnabled()` / `shouldShow()` di kelas promo.
 * Verifikasi: cari di jadx string "promo_module" atau "isPromoEnabled".
 */
object PromoModuleFingerprint : Fingerprint(
    name = "PromoModule",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf(),
    strings = listOf("promo_module", "isPromoEnabled"),
)

/**
 * Tracker analitik inti — dipakai [DisableAnalytics].
 * Target: method void `track(String)` di tracker Shopee / wrapper Firebase.
 * Verifikasi: cari di jadx "analytics_track" atau "firebase_analytics".
 */
object AnalyticsTrackerFingerprint : Fingerprint(
    name = "AnalyticsTracker",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    parameters = listOf("Ljava/lang/String;"),
    strings = listOf("analytics_track", "firebase_analytics"),
)

/**
 * Popup promo saat app dibuka — dipakai [RemovePromoPopups].
 * Target: method boolean `shouldShow()` di kelas PromoPopup / ModalManager.
 */
object PromoPopupFingerprint : Fingerprint(
    name = "PromoPopup",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf(),
    strings = listOf("show_promo_popup"),
)

/**
 * Filter item ads — dipakai [RemoveSponsoredItems].
 * Target: method boolean `isAd()` di model item feed/search.
 * Umumnya ada di kelas `ItemCard` / `ProductItem`.
 */
object SponsoredItemFingerprint : Fingerprint(
    name = "SponsoredItem",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf(),
    strings = listOf("is_ads", "is_sponsored"),
)

/**
 * Dialog cookie consent — dipakai [RejectCookies].
 * Target: method boolean `shouldShow()` di ConsentDialog / GDPR gate.
 */
object CookieConsentFingerprint : Fingerprint(
    name = "CookieConsent",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf(),
    strings = listOf("cookie_consent", "tracking_consent"),
)

/**
 * Saran pencarian — dipakai [HideSearchSuggestions].
 * Target: method `List getSuggestions(String)` di SearchSuggestionProvider.
 */
object SearchSuggestionsFingerprint : Fingerprint(
    name = "SearchSuggestions",
    returnType = "Ljava/util/List;",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf("Ljava/lang/String;"),
    strings = listOf("search_suggestion", "trending_search"),
)

// ─────────────────────────────────────────────────────────────────────
// B. Sembunyikan Fitur
// ─────────────────────────────────────────────────────────────────────

/**
 * Live entry point — dipakai [HideShopeeLive].
 * Target: method boolean `isEnabled()` di tab config atau LiveModule.
 */
object LiveEntryFingerprint : Fingerprint(
    name = "LiveEntry",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf(),
    strings = listOf("shopee_live", "live_tab"),
)

/**
 * Video entry point — dipakai [HideShopeeVideo].
 * Target: method boolean `isEnabled()` di tab config atau VideoModule.
 */
object VideoEntryFingerprint : Fingerprint(
    name = "VideoEntry",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf(),
    strings = listOf("shopee_video", "video_feed"),
)

// ─────────────────────────────────────────────────────────────────────
// D. Kustomisasi UI (bagian non-fingerprint di sini hanya untuk navigasi)
// ─────────────────────────────────────────────────────────────────────

/**
 * Coins activity — dipakai [DirectCoinsNav].
 * Target: method static yang mengembalikan Class activity Coins,
 * atau factory Intent ke halaman Coins.
 */
object CoinsActivityFingerprint : Fingerprint(
    name = "CoinsActivity",
    returnType = "Ljava/lang/Class;",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.STATIC),
    parameters = listOf(),
    strings = listOf("shopee_coins", "coins_activity"),
)

// ─────────────────────────────────────────────────────────────────────
// F. Patch Tambahan
// ─────────────────────────────────────────────────────────────────────

/**
 * Update gate — dipakai [DisableForceUpdate].
 * Target: method boolean yang memutuskan apakah update wajib.
 */
object ForceUpdateFingerprint : Fingerprint(
    name = "ForceUpdate",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf(),
    strings = listOf("force_update", "update_gate"),
)

/**
 * Splash ads — dipakai [RemoveSplashAds].
 * Target: method void yang menampilkan splash ad.
 */
object SplashAdFingerprint : Fingerprint(
    name = "SplashAd",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf(),
    strings = listOf("splash_ad", "splash_ad_loader"),
)

/**
 * "Open in app" banner — dipakai [RemoveOpenInAppBanner].
 * Target: method void yang menampilkan banner.
 */
object OpenInAppBannerFingerprint : Fingerprint(
    name = "OpenInAppBanner",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf(),
    strings = listOf("open_in_app", "open_in_shopee"),
)

// ─────────────────────────────────────────────────────────────────────
// Application.onCreate — dipakai FasterAnimations (multi-region fallback)
// ─────────────────────────────────────────────────────────────────────

/**
 * Application.onCreate Shopee — region ID.
 * Verifikasi nama kelas Application di jadx; contoh:
 *   com.shopee.app.ShopeeApplication#onCreate()
 * Jika nama berbeda, tambahkan varian `...Br`, `...Vn`, `...Ph`, `...My`.
 */
object ApplicationOnCreateFingerprint : Fingerprint(
    name = "ShopeeApplication.onCreate",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf(),
    classFingerprint = "Lcom/shopee/app/ShopeeApplication;",
)

/**
 * Application.onCreate Shopee — region BR (fallback).
 * ⚠️ Placeholder: ganti dengan nama kelas aktual setelah jadx.
 * Jika BR ternyata memakai kelas yang sama dengan ID, hapus object ini
 * dan hapus dari `targets` di FasterAnimations.kt.
 */
object ApplicationOnCreateFingerprintBr : Fingerprint(
    name = "ShopeeApplicationBr.onCreate",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf(),
    classFingerprint = "Lcom/shopee/br/ShopeeApplication;",
)

// ─────────────────────────────────────────────────────────────────────
// MainActivity.onResume — dipakai semua patch di folder automation/
// ─────────────────────────────────────────────────────────────────────

/**
 * MainActivity.onResume Shopee — titik hook bersama untuk automation.
 * Target: method void `onResume()` tanpa parameter di main activity.
 *
 * Jika nama kelas MainActivity berbeda antar region, buat varian:
 *   - ShopeeMainActivityOnResumeFingerprintVn
 *   - ShopeeMainActivityOnResumeFingerprintMy
 *   - ShopeeMainActivityOnResumeFingerprintPh
 *   - ShopeeMainActivityOnResumeFingerprintBr
 * lalu ubah kelima patch automation/ menjadi pola `targets.forEach` +
 * `runCatching` (sama seperti FasterAnimations.kt).
 */
object ShopeeMainActivityOnResumeFingerprint : Fingerprint(
    name = "ShopeeMainActivity.onResume",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC),
    parameters = listOf(),
    // ⚠️ Placeholder: ganti dengan nama kelas MainActivity aktual per region.
    classFingerprint = "Lcom/shopee/app/MainActivity;",
)