# Sistem Service AC

Repositori ini berisi latihan dan proyek Pemrograman Berorientasi Objek (PBO) menggunakan Java. Proyek terbaru di dalamnya adalah **Sistem Service AC**, aplikasi konsol sederhana untuk mencatat data pelanggan dan pesanan layanan perawatan atau perbaikan AC.

## Tentang Sistem

Program dijalankan melalui menu interaktif di terminal. Pengguna dapat:

1. Memasukkan nama, alamat, dan nomor HP pelanggan.
2. Membuat pesanan dengan memilih salah satu layanan:
   - **Cuci AC** — Rp75.000 per unit, dengan pilihan cakupan pembersihan.
   - **Tambah Freon** — Rp150.000 per unit, dengan informasi jenis freon.
   - **Perbaikan AC** — Rp200.000 per unit, dengan deskripsi kerusakan.
3. Melihat data pelanggan dan detail pesanan.
4. Melihat demonstrasi pengelolaan memori sederhana, termasuk variabel referensi, variabel sederhana, dan urutan pemanggilan method.

Total biaya dihitung berdasarkan harga layanan per unit dikalikan jumlah unit AC.

## Konsep PBO yang Digunakan

- **Enkapsulasi:** data pelanggan, pesanan, dan layanan disimpan pada atribut kelas dan diakses melalui getter/setter.
- **Pewarisan:** `CuciAC`, `TambahFreon`, dan `PerbaikanAC` merupakan turunan dari `LayananAC`.
- **Polimorfisme:** objek jenis layanan yang berbeda disimpan dan digunakan melalui referensi bertipe `LayananAC`.
- **Method overriding:** setiap jenis layanan menyesuaikan `tampilkanInfo()` untuk menampilkan informasi spesifik.
- **Komposisi:** `PesananServis` menyimpan objek layanan yang dipilih.

## Struktur Proyek

```text
SistemServiceAC/
├── pertemuan1/ ... pertemuan9/   # Versi dan tahapan latihan sebelumnya
└── pertemuan10/                  # Versi terbaru
    ├── Main.java
    ├── Pelanggan.java
    ├── PesananServis.java
    ├── LayananAC.java
    ├── CuciAC.java
    ├── TambahFreon.java
    └── PerbaikanAC.java
```

## Persyaratan

- Java Development Kit (JDK) yang menyediakan perintah `javac` dan `java`.

## Cara Menjalankan

Buka terminal dari folder proyek, lalu jalankan:

```powershell
cd SistemServiceAC\pertemuan10
javac *.java
java Main
```

## Catatan

Program ini merupakan aplikasi latihan berbasis konsol. Data hanya tersedia selama program berjalan dan belum disimpan ke database atau berkas. Kode pesanan saat ini menggunakan nilai tetap `SVC001`, dan tarif layanan ditentukan langsung di dalam kelas layanan.
