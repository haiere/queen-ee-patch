package queen.moon.patches.compat

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.patch.stringOption
import queen.moon.patches.shared.attachExtensionAndCompat
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions

val spoofSignaturePatch = bytecodePatch(
    name = "Spoof signature",
    description = "Bypasses APK signature checks. Optionally set the original signature SHA-256.",
    default = true,
) {
    attachExtensionAndCompat()

    val originalSignature by stringOption(
        name = "Original signature SHA-256",
        description = "Jika diisi, digunakan sebagai signature yang dikembalikan. Kosong = hanya bypass.",
        default = "",
    )

    execute {
        // Hook PackageManager.getPackageInfo → panggil SignatureSpoof.spoofPackageInfo
        // Placeholder; verifikasi method di smali:
        //   Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;
        // Untuk tiap pemanggilan yang relevan (biasanya di kelas Application atau SplashActivity),
        // sisipkan invoke-static {pkgInfo}, Lqueen/moon/extension/SignatureSpoof;->spoofPackageInfo(Landroid/content/pm/PackageInfo;)Landroid/content/pm/PackageInfo;
        // dan move-result-object kembali ke register yang sama.
        // Metode aman: hook method yang mengembalikan boolean "isValid" di kelas signature checker Shopee.
        // TODO isi setelah smali tersedia.
    }
}