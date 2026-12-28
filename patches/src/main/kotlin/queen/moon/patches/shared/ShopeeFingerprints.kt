package queen.moon.patches.shared

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.InstructionLocation
import app.morphe.patcher.literal
import app.morphe.patcher.methodCall
import app.morphe.patcher.opcode
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode

/**
 * Fingerprint untuk Shopee yang tahan terhadap obfuscation.
 * Strategi: match berdasarkan string resource, method call ke Android API,
 * dan literal constants yang jarang berubah antar versi/region.
 */

// ========== PRIVACY & ANALYTICS ==========

object FirebaseAnalyticsInitFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/analytics/FirebaseAnalytics;",  // Firebase SDK tidak diobfuscate
    name = "getInstance",
    returnType = "Lcom/google/firebase/analytics/FirebaseAnalytics;",
    parameters = listOf("Landroid/content/Context;"),
    filters = listOf(
        methodCall(
            definingClass = "Lcom/google/firebase/analytics/FirebaseAnalytics;",
            name = "getInstance"
        )
    )
)

object FirebaseLogEventFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/analytics/FirebaseAnalytics;",
    name = "logEvent",
    accessFlags = listOf(AccessFlags.PUBLIC),
    returnType = "V",
    parameters = listOf("Ljava/lang/String;", "Landroid/os/Bundle;"),
    filters = listOf(
        string("firebase_event"),  // Common Firebase internal string
        opcode(Opcode.IGET)
    )
)

object CrashlyticsInitFingerprint : Fingerprint(
    definingClass = "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;",
    name = "getInstance",
    returnType = "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;",
    filters = listOf(
        methodCall(
            definingClass = "Lcom/google/firebase/crashlytics/FirebaseCrashlytics;",
            name = "getInstance"
        )
    )
)

object ShopeeTrackerFingerprint : Fingerprint(
    // Match berdasarkan URL tracking yang umum digunakan Shopee
    definingClass = ":com/shopee/",  // Package prefix, tahan obfuscation
    name = "track",  // Method name umum untuk tracking
    returnType = "V",
    filters = listOf(
        string("https://tracking.shopee"),  // Tracking endpoint
        opcode(Opcode.INVOKE_VIRTUAL)
    )
)

// ========== PROMO & ADS ==========

object PromoBannerFingerprint : Fingerprint(
    definingClass = ":com/shopee/",
    name = "showBanner",
    returnType = "V",
    filters = listOf(
        string("promo_banner"),
        string("flash_sale"),
        opcode(Opcode.IF_EQZ)
    )
)

object SponsoredLabelFingerprint : Fingerprint(
    definingClass = ":com/shopee/",
    filters = listOf(
        string("Sponsored"),
        string("Ad"),
        opcode(Opcode.INVOKE_VIRTUAL)
    )
)

object PopupPromoFingerprint : Fingerprint(
    definingClass = ":com/shopee/",
    name = "showPopup",
    returnType = "V",
    filters = listOf(
        string("popup_promo"),
        string("discount"),
        opcode(Opcode.NEW_INSTANCE)
    )
)

// ========== UI COMPONENTS ==========

object ShopeeLiveTabFingerprint : Fingerprint(
    definingClass = ":com/shopee/",
    filters = listOf(
        string("shopee_live"),
        string("live_streaming"),
        opcode(Opcode.SGET)
    )
)

object ShopeeVideoTabFingerprint : Fingerprint(
    definingClass = ":com/shopee/",
    filters = listOf(
        string("shopee_video"),
        string("video_feed"),
        opcode(Opcode.SGET)
    )
)

// ========== SETTINGS & PREFS ==========

object SharedPreferencesEditFingerprint : Fingerprint(
    definingClass = "Landroid/content/SharedPreferences\$Editor;",
    name = "putBoolean",
    returnType = "Landroid/content/SharedPreferences\$Editor;",
    parameters = listOf("Ljava/lang/String;", "Z"),
    filters = listOf(
        methodCall(
            definingClass = "Landroid/content/SharedPreferences\$Editor;",
            name = "putBoolean"
        )
    )
)

// ========== SIGNATURE CHECK ==========

object PackageManagerGetSignatureFingerprint : Fingerprint(
    definingClass = "Landroid/content/pm/PackageManager;",
    name = "getPackageInfo",
    returnType = "Landroid/content/pm/PackageInfo;",
    parameters = listOf("Ljava/lang/String;", "I"),
    filters = listOf(
        literal(0x40),  // GET_SIGNATURES flag = 64
        opcode(Opcode.AND_INT)
    )
)

object SignatureVerifyFingerprint : Fingerprint(
    definingClass = "Ljava/security/Signature;",
    name = "verify",
    returnType = "Z",
    filters = listOf(
        methodCall(
            definingClass = "Ljava/security/Signature;",
            name = "verify"
        )
    )
)

// ========== WEBVIEW & THEME ==========

object WebViewSetDarkModeFingerprint : Fingerprint(
    definingClass = "Landroidx/webkit/WebViewClientCompat;",
    name = "onPageFinished",
    returnType = "V",
    parameters = listOf("Landroid/webkit/WebView;", "Ljava/lang/String;"),
    filters = listOf(
        methodCall(
            definingClass = "Landroid/webkit/WebView;",
            name = "evaluateJavascript"
        )
    )
)

object ForceDarkFingerprint : Fingerprint(
    definingClass = "Landroid/webkit/WebSettings;",
    name = "setForceDark",
    returnType = "V",
    parameters = listOf("I"),
    filters = listOf(
        literal(2),  // FORCE_DARK_ON
        opcode(Opcode.INVOKE_VIRTUAL)
    )
)
