package queen.moon.patches.settings

import app.morphe.patcher.patch.resourcePatch

val brandingPatch = resourcePatch(
    name = "Branding",
    description = "Renames app to 'Shopee Queen Moon'. Optional: change package name to install alongside original (advanced).",
    default = false,
) {
    compatibleWith(
        "com.shopee.id", "com.shopee.br", "com.shopee.ph",
        "com.shopee.my", "com.shopee.vn",
    )
    execute {
        // 1) Ganti app_name di res/values/strings.xml
        //    old: "Shopee" → new: "Shopee Queen Moon"
        // 2) Opsional: ganti package di AndroidManifest → butuh
        //    penggantian referensi package di semua kelas smali.
        //    Untuk kesederhanaan, default hanya ganti app_name.
        // TODO isi setelah resourcePatch API tersedia.
    }
}