# Queen Moon Patch

Bundle patch Morphe tidak resmi untuk aplikasi Shopee multi-region
(`com.shopee.id`, `com.shopee.br`, `com.shopee.ph`, `com.shopee.my`, `com.shopee.vn`).

> **Bukan proyek resmi Morphe.** Lihat [NOTICE](NOTICE).

## Daftar Patch

<!-- PATCHES_LIST_START -->
Daftar patch dihasilkan otomatis oleh `.github/workflows/release.yml`.
Jangan edit bagian ini secara manual.
<!-- PATCHES_LIST_END -->

## Instalasi

1. Unduh `patches-<versi>.mpp` dari halaman [Releases](../../releases).
2. Buka Morphe Desktop / Morphe Manager.
3. Muat bundle `.mpp` → pilih patch → apply ke APK Shopee.

## Build Lokal

```bash
./gradlew buildAndroid
# hasil: patches/build/libs/patches-<versi>.mpp
```

Peringatan

· Patch otomatisasi (check-in, farm, auto-tap) berpotensi melanggar
  Ketentuan Layanan Shopee. Gunakan dengan risiko sendiri.
· Patch MicroG hanya diperlukan pada perangkat tanpa Google Mobile Services.
· Fingerprint dapat berubah ketika Shopee merilis versi baru; laporkan
  masalah lewat issue template.

Versi Shopee yang Diuji

Region Package Versi Status
ID com.shopee.id — belum diuji
BR com.shopee.br — belum diuji
PH com.shopee.ph — belum diuji
MY com.shopee.my — belum diuji
VN com.shopee.vn — belum diuji

Lisensi

GPL-3.0 — lihat LICENSE.

```

### `NOTICE`

```text
Queen Moon Patch
Copyright (C) 2026 haiere

Proyek ini TIDAK berafiliasi dengan, tidak disponsori oleh, dan tidak
mewakili proyek Morphe resmi (https://github.com/MorpheApp).

Nama "Morphe" hanya digunakan sebagai referensi format bundle patch
(.mpp) dan framework yang kompatibel. Semua kode di repositori ini
adalah karya independen kecuali bagian yang secara eksplisit menyatakan
sebaliknya.

Bagian template berasal dari https://github.com/MorpheApp/morphe-patches-template
yang dilisensikan di bawah GPL-3.0.
```

.releaserc

Biarkan sesuai template. Jika belum ada, isi default:

```json
{
  "branches": ["main"],
  "plugins": [
    "@semantic-release/commit-analyzer",
    "@semantic-release/release-notes-generator",
    ["@semantic-release/changelog", { "changelogFile": "CHANGELOG.md" }],
    ["@semantic-release/git", {
      "assets": ["CHANGELOG.md", "PATCHES.md", "patches-list.json", "patches-bundle.json"],
      "message": "chore(release): ${nextRelease.version}"
    }],
    "@semantic-release/github"
  ]
}
```

.github/ISSUE_TEMPLATE/bug_report.yml

```yaml
name: Bug report
description: Laporkan bug pada Queen Moon Patch
labels: [bug]
body:
  - type: markdown
    attributes:
      value: |
        Terima kasih telah melapor. Pastikan Anda sudah membaca README dan
        melihat issue yang ada di https://github.com/haiere/queen-moon-patch/issues.
  - type: input
    id: patch-version
    attributes:
      label: Versi Queen Moon Patch
      placeholder: "1.2.3"
    validations: { required: true }
  - type: input
    id: shopee-version
    attributes:
      label: Versi Shopee + region
      placeholder: "com.shopee.id 3.87.12"
    validations: { required: true }
  - type: textarea
    id: description
    attributes:
      label: Deskripsi masalah
    validations: { required: true }
  - type: textarea
    id: logcat
    attributes:
      label: Logcat (opsional)
      render: shell
```

.github/ISSUE_TEMPLATE/feature_request.yml

```yaml
name: Feature request
description: Usulkan patch atau opsi baru
labels: [enhancement]
body:
  - type: textarea
    id: idea
    attributes:
      label: Ide patch
      description: Fitur apa yang Anda inginkan? Sertakan alasan.
    validations: { required: true }
  - type: textarea
    id: risk
    attributes:
      label: Risiko yang Anda perkirakan
```

.github/ISSUE_TEMPLATE/config.yml

```yaml
blank_issues_enabled: false
contact_links:
  - name: Diskusi
    url: https://github.com/haiere/queen-moon-patch/discussions
    about: Tanya jawab umum
```

.github/scripts/generate_patches_readme.py

```python
#!/usr/bin/env python3
"""
Mengganti blok di antara <!-- PATCHES_LIST_START --> dan <!-- PATCHES_LIST_END -->
di README.md dengan daftar patch yang dihasilkan build (patches-list.json).
Dijalankan oleh release.yml sebelum semantic-release commit.
"""
import json
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
README = ROOT / "README.md"
LIST = ROOT / "patches-list.json"

BLOCK = re.compile(
    r"<!-- PATCHES_LIST_START -->.*?<!-- PATCHES_LIST_END -->",
    re.DOTALL,
)

def main() -> None:
    if not LIST.exists():
        raise SystemExit(f"patches-list.json tidak ditemukan: {LIST}")

    data = json.loads(LIST.read_text(encoding="utf-8"))
    lines = ["| Patch | Deskripsi | Default |", "|---|---|---|"]
    for p in data:
        name = p.get("name", "(tanpa nama)")
        desc = p.get("description", "").replace("|", "\\|")
        default = "✅" if p.get("default") else "⬜"
        lines.append(f"| **{name}** | {desc} | {default} |")

    replacement = "<!-- PATCHES_LIST_START -->\n" + "\n".join(lines) + "\n<!-- PATCHES_LIST_END -->"
    text = README.read_text(encoding="utf-8")
    if BLOCK.search(text):
        text = BLOCK.sub(replacement, text, count=1)
    else:
        text = text.rstrip() + "\n\n" + replacement + "\n"
    README.write_text(text, encoding="utf-8")
    print(f"README.md diperbarui dengan {len(data)} patch.")

if __name__ == "__main__":
    main()
```

.github/workflows/issue_triage.yml (opsional)

Biarkan sesuai template jika sudah ada. Jika tidak, dan Anda tidak memiliki OPENROUTER_API_KEY, biarkan file ini tidak ada — issue tetap dikelola manual.

---

7. Urutan Commit di dev

```bash
# 1. Kerangka
git add build.gradle.kts settings.gradle.kts patches/build.gradle.kts \
        extensions/extension/build.gradle.kts \
        extensions/extension/src/main/AndroidManifest.xml \
        NOTICE README.md
git commit -m "chore: bootstrap Queen Moon Patch skeleton from Morphe template"

# 2. Shared
git add patches/src/main/kotlin/queen/moon/patches/shared/ \
        patches/src/main/kotlin/queen/moon/patches/Patches.kt
git commit -m "feat(shared): add 5-region compatibility, shared fingerprints, hook helpers"

# 3. Extension runtime
git add extensions/extension/src/main/java/queen/moon/extension/
git commit -m "feat(extension): add runtime settings, privacy guard, theme engine, signature spoof, MicroG helper"

# 4. Patch privasi
git add patches/src/main/kotlin/queen/moon/patches/privacy/
git commit -m "feat(privacy): add disable promotions, analytics, popups, sponsored, cookies, search suggestions"

# 5. Patch hide
git add patches/src/main/kotlin/queen/moon/patches/hide/
git commit -m "feat(hide): add hide Shopee Live and Shopee Video"

# 6. Kompatibilitas
git add patches/src/main/kotlin/queen/moon/patches/compat/
git commit -m "feat(compat): add MicroG v8 support and signature spoof patch"

# 7. Tema
git add patches/src/main/kotlin/queen/moon/patches/theme/
git commit -m "feat(theme): add force dark mode and theme customization"

# 8. Navigasi
git add patches/src/main/kotlin/queen/moon/patches/navigation/
git commit -m "feat(navigation): add custom home screen, floating nav bar, direct coins shortcut"

# 9. Otomatisasi
git add patches/src/main/kotlin/queen/moon/patches/automation/
git commit -m "feat(automation): add optional check-in, gift queue, farm, watering, auto-tap"

# 10. Pengaturan
git add patches/src/main/kotlin/queen/moon/patches/settings/
git commit -m "feat(settings): add Queen Moon settings screen and branding patch"

# 11. CI
git add .github/
git commit -m "chore(ci): add README generator, issue templates, triage config"

# 12. Verifikasi
./gradlew buildAndroid
# uji .mpp di Morphe Desktop (APK ID dulu)
```

---

8. Yang Masih Memerlukan Data Anda

Untuk mengganti placeholder menjadi fingerprint final, kirimkan:

1. Output jadx (atau potongan smali) dari com.shopee.id versi terbaru untuk kelas-kelas penanda di daftar ShopeeFingerprints.kt.
2. AndroidManifest.xml hasil apktool d → untuk memetakan Application class, splash activity, dan provider GMS.
3. apksigner verify --print-certs output → untuk mode signature spoof ketat.

Tanpa data ini, semua patch di atas akan gagal apply karena fingerprint belum cocok. Begitu file tersedia, saya bisa mengganti setiap strings = listOf(...) dengan nilai spesifik dan menambahkan Fingerprint alternatif per region bila diperlukan.