# StockFlow — Aplikasi Manajemen Inventaris Gudang (UTS Pemrograman Bergerak)

Aplikasi Android berbasis **Java (XML Views)** untuk studi kasus **Manajemen Inventaris Gudang (StockFlow)** yang memenuhi seluruh ketentuan UTS Pemrograman Bergerak (IF702 - PJJ Informatika, Universitas Siber Asia).

## Fitur Utama

1. **SplashScreen (`SplashScreenActivity`)**
   - Menampilkan logo, nama aplikasi (`STOCKFLOW`), subtitle, dan indikator loading selama **3 detik** sebelum berpindah otomatis ke halaman Login.
2. **Login (`LoginActivity`)**
   - Memiliki 3 inputan: `Username`, `Password`, dan `Status` (`Spinner` dengan 2 item: **Admin** dan **User**).
   - Tombol **Login**, **Reset**, dan tautan menuju halaman **Register**.
   - Kredensial Demo:
     - **Admin**: `admin` / `admin123`
     - **User**: `user` / `user123`
   - Hak akses fitur pada Dashboard menyesuaikan pilihan **Status** pada Spinner (`Admin` = Akses Penuh, `User` = Akses Terbatas).
3. **Register (`RegisterActivity`)**
   - Memiliki form `Username`, `Password`, `Status` (`Spinner`), tombol **Register** (tanpa aksi saat diklik sesuai ketentuan soal), tombol **Reset**, serta tautan kembali ke **Login**.
4. **Dashboard (`DashboardActivity`) dengan 3 Menu Bottom Navigation (Fragment)**
   - **Stok (`StokFragment`)**: Menampilkan nama pengguna, status akses, ringkasan SKU, serta fitur berbasis role:
     - **Admin (6 fitur penuh)**: Kelola Barang, Barang Masuk, Barang Keluar, Kelola Pengguna, Laporan Stok, Pengaturan.
     - **User (3 fitur terbatas)**: Lihat Stok, Ambil Barang, Bantuan.
   - **Transaksi (`TransaksiFragment`)**: Menampilkan riwayat barang masuk & keluar. Admin dapat mencatat transaksi baru, sedangkan User hanya mode lihat saja.
   - **Profil (`ProfilFragment`)**: Menampilkan detail akun, divisi, hak fitur, dan tombol Logout.
5. **Logout**
   - Tersedia tombol **Logout** di pojok kanan atas Dashboard (serta di halaman Profil) dengan dialog konfirmasi untuk kembali ke halaman Login.

## Cara Menjalankan

1. Buka folder proyek ini di **Android Studio** (atau jalankan `./gradlew assembleDebug` melalui terminal).
2. Pilih emulator atau perangkat Android (minimal Android 7.0 / API 24).
3. Klik **Run**.
