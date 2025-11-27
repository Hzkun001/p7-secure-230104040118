# SecureAuth: Modern Android Security Dashboard

**SecureAuth** adalah sebuah aplikasi Android modern yang dirancang sebagai dasbor keamanan akun. Aplikasi ini dibangun sepenuhnya dengan Jetpack Compose dan Material 3, mengedepankan desain yang bersih, intuitif, dan pengalaman pengguna yang responsif.

Fokus utama aplikasi ini adalah untuk menyajikan informasi keamanan yang seringkali kompleks menjadi sesuatu yang mudah dipahami, visual, dan dapat ditindaklanjuti oleh pengguna.

![Aplikasi SecureAuth](https://raw.githubusercontent.com/username/repo/main/docs/secureauth-hero.png)  
*Catatan: Anda perlu mengganti URL gambar di atas dengan screenshot aplikasi Anda.*

---

## ✨ Fitur Utama

- **Dasbor Keamanan Interaktif**: Memberikan skor keamanan dinamis dan ringkasan status perlindungan akun secara real-time.
- **Daftar Keamanan (Security Checklist)**: Memandu pengguna untuk mengaktifkan fitur keamanan yang belum aktif dengan navigasi langsung ke halaman pengaturan.
- **Manajemen Akun Terpusat**: Dua tab utama—**"Ringkasan"** dan **"Keamanan"**—memudahkan pengguna memantau dan mengelola akun mereka.
- **Lokalisaasi Bahasa Indonesia**: Seluruh antarmuka pengguna disajikan dalam Bahasa Indonesia yang natural dan mudah dipahami.
- **Desain Glassmorphism Modern**: Menggunakan efek "kaca" yang terinspirasi dari iOS untuk menciptakan tampilan yang elegan dan berlapis tanpa mengorbankan performa.
- **Tema Adaptif**: Mendukung tema terang (Light Mode) dengan nuansa pastel dan tema gelap (Dark Mode) secara konsisten di seluruh aplikasi.
- **Navigasi Modern**: Dibangun dengan Navigation Compose untuk alur navigasi yang kokoh, serta mendukung gestur kembali (swipe-back) bawaan Android.
- **Dialog Konfirmasi**: Mencegah pengguna keluar dari aplikasi secara tidak sengaja.

---

## 🚀 Teknologi & Arsitektur

Aplikasi ini dibangun dengan mengikuti praktik terbaik pengembangan Android modern:

- **UI**: 100% [Jetpack Compose](https://developer.android.com/jetpack/compose) & [Material 3](https://m3.material.io/).
- **Arsitektur**: Single-Activity Architecture dengan alur navigasi yang dikelola oleh [Navigation Compose](https://developer.android.com/jetpack/compose/navigation).
- **Asynchronous**: Menggunakan [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) untuk operasi latar belakang.
- **State Management**: Menggunakan `rememberSaveable` untuk mempertahankan state UI di seluruh perubahan konfigurasi dan proses.
- **Bahasa**: [Kotlin](https://kotlinlang.org/) sebagai bahasa utama.

#### Ketergantungan Utama

- `androidx.compose.material3`
- `androidx.compose.animation`
- `androidx.navigation:navigation-compose`
- `androidx.lifecycle:lifecycle-runtime-ktx`
- `androidx.activity:activity-compose`

---

## 📁 Struktur Proyek

Struktur proyek diatur agar mudah dinavigasi dan diskalakan:

```
app/src/main/java/id/antasari/p7_modern_ui_230104040118/
├── navigation/         # Pengelolaan rute navigasi (AppScreen.kt)
├── ui/
│   ├── components/     # Komponen UI yang dapat digunakan kembali (GlassCard, PrimaryButton, dll.)
│   ├── theme/          # Definisi tema, warna, dan tipografi (Color.kt, Theme.kt, Type.kt)
│   └── ...
├── MainActivity.kt     # Entry point utama aplikasi & NavHost
├── LoginScreen.kt      # Layar login & registrasi
├── HomeScreen.kt       # Dasbor utama dengan tab
├── SettingsScreen.kt   # Layar pengaturan akun
└── ...
```

---

## 🛠️ Cara Menjalankan Proyek

1.  **Clone repositori ini:**
    ```bash
    git clone https://github.com/username/secureauth-repo.git
    ```
2.  **Buka dengan Android Studio:**
    Buka proyek yang sudah di-clone dengan Android Studio versi terbaru (disarankan Iguana atau yang lebih baru).
3.  **Sinkronkan Gradle:**
    Biarkan Android Studio mengunduh semua dependensi yang diperlukan.
4.  **Jalankan Aplikasi:**
    Pilih target (emulator atau perangkat fisik) dan klik **Run**.

---

## 🎨 Kustomisasi & Branding

- **Warna**: Semua warna didefinisikan secara terpusat di `ui/theme/Color.kt`. Anda dapat dengan mudah mengganti palet warna terang dan gelap di sana.
- **Tipografi**: Gaya teks (judul, body, label) diatur di `ui/theme/Type.kt`.
- **Komponen**: Komponen seperti `GlassCard.kt` dan `PrimaryButton.kt` dirancang untuk dapat digunakan kembali dan mudah dimodifikasi.

---