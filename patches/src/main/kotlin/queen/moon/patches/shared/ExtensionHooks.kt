package queen.moon.patches.shared

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.instructions
import app.morphe.patcher.patch.BytecodePatchBuilder
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.patch.PatchBuilder

/**
 * Utilitas hook. Semua patch memakai helper ini agar pola konsisten.
 */

/** Menambahkan dependensi extension + compat 5 region ke setiap patch. */
fun BytecodePatchBuilder.attachExtensionAndCompat() {
    extendWith("extensions/extension.mpe")
    compatibleWith(*SHOPEE_PACKAGES)
}

/**
 * Menyuntikkan hook boolean: jika [extensionMethod] mengembalikan true,
 * method asli langsung return [earlyReturn]. Jika false, eksekusi method asli.
 *
 * @param extensionDescriptor contoh: Lqueen/moon/extension/PrivacyGuard;->shouldBlockAnalytics()Z
 * @param earlyReturn nilai return awal bila hook true (mis. "0" untuk false, "1" untuk true)
 */
fun app.morphe.patcher.Method.installBooleanGuard(
    extensionDescriptor: String,
    earlyReturn: String,
) {
    val reg = "v0"
    val body = """
        invoke-static {}, $extensionDescriptor
        move-result $reg
        if-eq $reg, ${if (earlyReturn == "1") "1" else "0"}, :queen_moon_continue
        return $earlyReturn
        :queen_moon_continue
    """.trimIndent()
    addInstructions(0, body)
}