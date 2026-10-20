# DessertRecycleView - Modul 2 (PAM)

Proyek modifikasi tampilan halaman Dessert menjadi `RecyclerView` pada aplikasi Android sesuai panduan praktikum Materi 6: RecyclerView (Pemrograman Aplikasi Mobile).

## Spesifikasi Proyek
- **Nama Proyek:** DessertRecycleView
- **Package Name:** `lat.pam.desertrecycleview`
- **Min SDK:** API 27 (Android 8.1 Oreo)
- **Target / Compile SDK:** API 35 / 36
- **Bahasa Pemrograman:** Kotlin

## Fitur & Komponen Utama
- `circle_background.xml`: Drawable resource berbentuk oval dengan background kustom.
- **Aset Gambar Dessert:** `donut_circle.png`, `icecream_circle.png`, dan `froyo_circle.png`.
- `activity_main.xml`: Menggunakan `androidx.coordinatorlayout.widget.CoordinatorLayout`, header judul "Droid Desserts", serta `RecyclerView` dengan padding horizontal 24dp.
- `itemdesert.xml`: Layout baris dessert dengan avatar sirkular (90dp x 90dp) dan deskripsi teks responsif.
- `Dessert.kt`: Data class model dengan atribut `description: String`, `imageRes: Int`, dan `colorHex: String`.
- `DessertAdapter.kt`: Adapter `RecyclerView` dengan pewarnaan dinamis background lingkaran menggunakan `GradientDrawable` berdasarkan kode HEX masing-masing dessert.
- `MainActivity.kt`: Implementasi `enableEdgeToEdge()`, penanganan `WindowInsetsCompat`, dan konfigurasi dataset dessert.
