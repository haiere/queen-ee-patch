package queen.moon.patches.shared

/**
 * Daftar package Shopee yang didukung.
 * Semua patch memanggil compatibleWith(*SHOPEE_PACKAGES).
 */
val SHOPEE_PACKAGES: Array<String> = arrayOf(
    "com.shopee.id",
    "com.shopee.br",
    "com.shopee.ph",
    "com.shopee.my",
    "com.shopee.vn",
)

/**
 * Versi Shopee yang sudah diuji (dipakai di tabel kompatibilitas README).
 * Kosong = belum ada versi teruji; patch tetap dicoba di versi apa pun.
 */
val SHOPEE_TESTED_VERSIONS: Array<String> = arrayOf(
    // isi setelah uji nyata, mis.:
    // "3.87.12",
)