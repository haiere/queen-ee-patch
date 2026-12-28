package queen.moon.patches.compat

import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.patch.booleanOption
import queen.moon.patches.shared.attachExtensionAndCompat

val microGSupportPatch = bytecodePatch(
    name = "MicroG v8 support",
    description = "Allows Google sign-in and notifications via MicroG (GmsCore v8).",
    default = false,
) {
    attachExtensionAndCompat()
    // Ganti referensi package GMS ke MicroG. Referensi nyata ada di
    // AndroidManifest (via resourcePatch) dan di kelas yang memeriksa
    // com.google.android.gms.common.GoogleApiAvailability.
    // Pola yang dipakai Morphe: transformasi string di bytecode.
    execute {
        // TODO verifikasi nama method pemeriksa GMS di smali Shopee.
        // Placeholder: ganti PackageManager.hasSystemFeature("com.google.android.gms") dsb.
        // Bila Anda memakai pola patch GmsCore dari Morphe resmi, salin
        // transformasinya ke sini lalu sesuaikan nama package target.
    }
}