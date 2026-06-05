# Aplikasi Pencatatan Keuangan Android

Project Android sederhana untuk tugas Mobile Programming.

## Fitur

- Menampilkan saldo total.
- Menambah transaksi pemasukan dan pengeluaran.
- Menyimpan data transaksi menggunakan SQLite lokal.
- Menampilkan riwayat transaksi dengan RecyclerView.
- Menghapus transaksi dengan cara tekan lama item transaksi.
- Validasi input agar nama dan jumlah tidak kosong.

## Cara menjalankan

1. Buka Android Studio.
2. Pilih **Open**.
3. Pilih folder `AplikasiKeuanganAndroid`.
4. Tunggu Gradle Sync selesai.
5. Klik **Run** untuk menjalankan aplikasi di emulator atau HP Android.

## Struktur file penting

- `MainActivity.kt` — halaman utama, menghitung saldo, dan menampilkan daftar transaksi.
- `TambahTransaksiActivity.kt` — halaman form tambah transaksi.
- `DatabaseHelper.kt` — pengelolaan database SQLite.
- `Transaksi.kt` — model data transaksi.
- `TransaksiAdapter.kt` — adapter untuk RecyclerView.
"# tugas-mobile-24042231001" 
