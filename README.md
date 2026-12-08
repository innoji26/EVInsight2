# ⚡ EVInsight

**EVInsight** adalah aplikasi Android berbasis Kotlin yang dirancang sebagai pusat informasi lengkap seputar ekosistem kendaraan listrik (*Electric Vehicle / EV*). Aplikasi ini membantu pengguna membaca berita terbaru, mempelajari dasar-dasar EV, menjelajahi katalog kendaraan listrik, membandingkan biaya perjalanan listrik vs bensin, hingga menemukan stasiun pengisian daya (SPKLU) terdekat secara *real-time*.

---

## ✨ Fitur Utama

- **🔐 Autentikasi Google**
  - Masuk menggunakan akun Google melalui Android **Credential Manager** yang terintegrasi dengan **Firebase Authentication**.
- **📰 Berita Terkini & Pusat Edukasi EV**
  - Berita seputar kendaraan listrik dari **Firebase Realtime Database** dengan filter kategori (*Vehicle, Battery, Charging, Regulation, Investment, Market, Technology*), *infinite scroll pagination*, *pull-to-refresh*, dan *shimmer loading*.
  - Modul edukasi EV interaktif yang membahas 10 topik utama (sejarah EV, cara kerja, jenis EV seperti BEV/HEV/PHEV/FCEV, baterai, sistem charging, mitos vs fakta, hingga tips penggunaan).
- **🚗 Katalog Kendaraan Listrik**
  - Daftar kendaraan listrik dengan tampilan grid responsif dan filter kategori (*Mobil, Motor, Bus, Truk*).
  - Fitur **Favorit** yang tersimpan per akun pengguna di Firebase.
  - Halaman detail spesifikasi lengkap (estimasi harga, kapasitas baterai, jarak tempuh, tenaga & torsi motor, serta dukungan *DC fast charging*).
- **📍 Pencari Stasiun Pengisian (SPKLU) Terdekat**
  - Terintegrasi dengan **Google Maps SDK** dan **Fused Location Provider**.
  - Filter radius pencarian (`5 km`, `10 km`, `25 km`, `50 km`) menggunakan kalkulasi jarak geografis.
  - Menampilkan daftar stasiun terdekat via *Bottom Sheet*, garis rute (*polyline*) pada peta, informasi tarif, jenis soket pengisian, serta pintasan navigasi langsung ke Google Maps.
- **💰 Simulasi Perbandingan Biaya Perjalanan**
  - Menghitung estimasi biaya perjalanan berdasarkan jarak tempuh (km) untuk membandingkan beberapa model EV (Hyundai Ioniq 5, Nissan Leaf, Wuling Air ev) dengan kendaraan bensin LCGC (Pertalite & Pertamax).
- **👤 Profil & Tema Gelap**
  - Menampilkan informasi profil pengguna, dukungan **Dark Mode / Light Mode**, informasi versi aplikasi, dan kontak dukungan.

---

## 🛠️ Teknologi & Library

- **Bahasa**: Kotlin (`2.2.21`)
- **Arsitektur**: MVVM (*Model–View–ViewModel*) dengan `LiveData` & `StateFlow`
- **UI**: XML Layout, ViewBinding, Material Components (`1.14.0`), `ViewPager2`, `SwipeRefreshLayout`, Facebook Shimmer, Lottie, CircleImageView, Glide
- **Backend & Cloud**:
  - Firebase Authentication
  - Firebase Realtime Database
  - Firebase Cloud Firestore & Storage
  - Firebase Performance Monitoring
- **Maps & Location**: Google Play Services Maps & Location
- **Autentikasi**: AndroidX Credentials & Google ID Library
- **SDK**: `minSdk 26` | `targetSdk 36` | AGP `9.2.1`

---

## 📁 Struktur Proyek

```text
app/src/main/java/com/innoji/evinsight2/
├── data/
│   ├── model/         # Data class (CatalogEvItem, ChargingStationItem, NewsItem, CostItem, dll.)
│   └── repository/    # Akses data Firebase, Auth, Onboarding, dan simulasi biaya
├── ui/
│   ├── splashScreen/  # Pengecekan sesi & onboarding awal
│   ├── onboarding/    # Halaman pengenalan fitur dengan ViewPager2
│   ├── login/         # Google Sign-In menggunakan Credential Manager
│   ├── home/          # Berita EV & navigasi utama (BottomNavigationView)
│   ├── education/     # Daftar & detail topik edukasi EV
│   ├── catalog/       # Katalog EV, filter kategori, favorit, dan detail spesifikasi
│   ├── chargingStation/ # Peta Google Maps, pencarian radius, dan detail soket SPKLU
│   ├── cost/          # Kalkulator perbandingan biaya listrik vs bensin
│   └── profile/       # Profil pengguna, pengaturan Dark Mode, dan logout
└── utils/             # Utilitas peta & preferensi tema
```

---

## ⚙️ Konfigurasi & Menjalankan Proyek

1. **Clone repository**
   ```bash
   git clone https://github.com/username/EVInsight2.git
   ```
2. **Buka di Android Studio** dan lakukan *Gradle Sync*.
3. **Konfigurasi Firebase**:
   - Siapkan proyek di [Firebase Console](https://console.firebase.google.com/).
   - Aktifkan **Authentication (Google)** dan **Realtime Database** (`news_ev`, `ev_catalog`, `charging_station`, `favorites`).
   - Unduh file `google-services.json` milik Anda dan letakkan di folder `app/`.
4. **Konfigurasi Google Maps API Key**:
   - Aktifkan **Maps SDK for Android** di Google Cloud Console.
   - Masukkan API Key Anda pada `app/src/main/AndroidManifest.xml` (atau simpan melalui `local.properties`).
5. **Build & Run** pada emulator atau perangkat Android (minimal Android 8.0 / API 26).
