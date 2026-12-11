# Pertemuan 11 — Exception Handling & Polymorphism

**Nama:** Rafi Andiansyah  
**Mata Kuliah:** Pemrograman Berorientasi Objek (PBO)

Di pertemuan ini, ada tiga bagian yang dikerjakan:
1. Latihan Exception Handling dari soal 1 sampai 5.
2. Penerapan Polymorphism pada project.
3. Penerapan Exception Handling pada project.

Source code untuk setiap soal bisa dilihat di folder `Soal1` sampai `Soal5`. File project jasa maintenance AC ada di folder `Project`.

---

## Bagian 1 — Latihan Exception Handling

### Soal 1 — Tebak Output

**Output:**

```
A
C
D
E
```

**Penjelasan:**
- `"A"` tetap muncul karena dicetak sebelum error terjadi.
- Saat program mengakses `angka[3]`, muncul `ArrayIndexOutOfBoundsException` karena array hanya memiliki indeks 0, 1, dan 2. Setelah error terjadi, proses di dalam blok `try` langsung berhenti.
- Baris `"B"` tidak tercetak karena posisinya berada setelah baris yang menyebabkan error.
- Program kemudian menjalankan blok `catch` yang sesuai dan mencetak `"C"`.
- Setelah itu, blok `finally` tetap dijalankan dan mencetak `"D"`.
- Karena exception sudah ditangani, program melanjutkan proses ke baris setelah `try-catch-finally`, lalu mencetak `"E"`.

Kode: [`Soal1/Soal1.java`](Soal1/Soal1.java)

---

### Soal 2 — Identifikasi Jenis Exception

| No | Kode | Exception | Penyebab |
|----|------|-----------|----------|
| 1 | `int hasil = 15 / 0;` | `ArithmeticException` | Pembagian bilangan bulat dengan nol ("/ by zero"). |
| 2 | `String nama = null; nama.length()` | `NullPointerException` | Memanggil method pada referensi yang bernilai `null`. |
| 3 | `Integer.parseInt("sepuluh")` | `NumberFormatException` | String tidak bisa dikonversi menjadi angka. |
| 4 | `int[] data = {1, 2}; data[5]` | `ArrayIndexOutOfBoundsException` | Indeks 5 di luar batas array (0–1). |

Setiap jenis exception pada tabel sudah dicek dengan menjalankan program [`Soal2/Soal2.java`](Soal2/Soal2.java).

---

### Soal 3 — Cari dan Perbaiki Bug

**Bug 1: Urutan blok `catch` menyebabkan compile error.**  
Pada kode awal, `catch (Exception e)` ditulis lebih dulu daripada `catch (InputMismatchException e)`. Karena `Exception` merupakan parent dari `InputMismatchException`, blok yang lebih umum akan menangkap exception tersebut lebih dahulu. Akibatnya, Java menganggap blok `catch` yang spesifik tidak mungkin dijalankan dan menampilkan error `exception InputMismatchException has already been caught`.  
**Perbaikan:** letakkan `catch` yang lebih spesifik di bagian atas, lalu `catch (Exception e)` setelahnya.

**Bug 2: Input yang salah membuat perulangan terus berjalan.**  
Ketika `sc.nextInt()` menerima input yang bukan angka, misalnya `abc`, input tersebut masih tersimpan di buffer Scanner. Saat perulangan dimulai lagi, `nextInt()` membaca input yang sama dan kembali gagal. Akibatnya, program terus mengulang error.  
**Perbaikan:** tambahkan `sc.nextLine()` di dalam blok `catch` supaya input yang salah dibuang dari buffer.

**Kode setelah perbaikan:**

```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break;
            } catch (InputMismatchException e) {   // spesifik di ATAS
                System.out.println("Harus berupa angka!");
                sc.nextLine();                      // buang input salah dari buffer
            } catch (Exception e) {                // umum di BAWAH
                System.out.println("Terjadi error lain.");
                sc.nextLine();
            }
        }
        sc.close();
    }
}
```

**Contoh hasil saat program dijalankan** dengan input `abc`, `12x`, lalu `17`:

```
Masukkan umur: Harus berupa angka!
Masukkan umur: Harus berupa angka!
Masukkan umur: Umur: 17
```

Kode: [`Soal3/Soal3.java`](Soal3/Soal3.java)

---

### Soal 4 — Penggunaan `throw` dan `throws`

```java
public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);   // kasus gagal
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        // kasus lain (jumlah 0 dan berhasil) ada di file Soal4.java
    }
}
```

**Output:**

```
Error: Saldo tidak mencukupi
Error: Jumlah penarikan harus lebih dari 0
Penarikan berhasil. Sisa saldo: 30000
```

**Penjelasan:**
- `throw` digunakan untuk melempar objek exception dari dalam method.
- `throws` ditulis pada deklarasi method untuk memberi tahu bahwa method tersebut dapat melempar exception. Method yang memanggilnya harus menangani exception dengan `try-catch` atau meneruskannya lagi.
- `e.getMessage()` digunakan untuk mengambil pesan yang ditulis saat objek exception dibuat, misalnya melalui `new Exception("...")`.

Kode: [`Soal4/Soal4.java`](Soal4/Soal4.java)

---

### Soal 5 — Multi-catch + Loop + `finally`

```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();
                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;   // b == 0 -> ArithmeticException
                System.out.println("Hasil " + a + " / " + b + " = " + hasil);
                break;               // berhasil -> keluar loop
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka bulat!");
                sc.nextLine();       // buang input salah
            } catch (ArithmeticException e) {
                System.out.println("Pembagi (b) tidak boleh 0!");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }
        sc.close();
    }
}
```

**Contoh hasil program** saat menerima input `a`, kemudian `10 0`, lalu `10 2`:

```
Masukkan bilangan a: Input harus berupa angka bulat!
--- Proses pengecekan selesai ---
Masukkan bilangan a: Masukkan bilangan b: Pembagi (b) tidak boleh 0!
--- Proses pengecekan selesai ---
Masukkan bilangan a: Masukkan bilangan b: Hasil 10 / 2 = 5
--- Proses pengecekan selesai ---
```

**Catatan:**
- `InputMismatchException` dan `ArithmeticException` ditangani dengan blok `catch` yang berbeda karena pesan error yang ditampilkan juga berbeda.
- Blok `finally` dijalankan pada setiap percobaan, termasuk saat perhitungan berhasil dan program menjalankan `break`.
- `sc.nextLine()` pada `catch` pertama diperlukan untuk membuang input yang salah. Tanpa baris tersebut, program bisa terus membaca input yang sama dan mengulang error seperti pada Soal 3.

Kode: [`Soal5/Soal5.java`](Soal5/Soal5.java)

---

## Bagian 2 — Implementasi Polymorphism ke Project

Project yang digunakan adalah **Jasa Maintenance AC**, yang source code-nya berada di folder [`Project`](Project).

Hierarki class:

```
LayananAC (parent)
 ├── CuciAC
 ├── TambahFreon
 └── PerbaikanAC
```

Pada project ini, polymorphism diterapkan melalui beberapa bagian berikut:

| Jenis | Di mana | Penjelasan |
|-------|---------|------------|
| **Overriding** | `tampilkanInfo()` di `CuciAC`, `TambahFreon`, `PerbaikanAC` | Tiap child menampilkan info tambahan sendiri (cakupan, jenis freon, deskripsi kerusakan). |
| **Overriding** | `hitungBiaya(int)` di `CuciAC` dan `PerbaikanAC` | `CuciAC`: tambahan Rp25.000/unit jika cakupan mengandung "outdoor". `PerbaikanAC`: tambahan biaya survei Rp50.000 per pesanan. `TambahFreon` memakai versi parent. |
| **Overloading** | `hitungBiaya(int, double)` di `LayananAC` | Nama sama, parameter beda: menghitung biaya dengan diskon persen. |
| **Parent reference → child object** | `Main.buatPesanan()`, `PesananServis.layanan` | Variabel bertipe `LayananAC` menampung `CuciAC` / `TambahFreon` / `PerbaikanAC`. |
| **Dynamic dispatch** | `PesananServis.hitungTotalBiaya()` | Memanggil `layanan.hitungBiaya(jumlahAC)` tanpa tahu tipe aslinya; Java memilih versi child yang sesuai saat runtime. |

Pada menu **6. Demonstrasi Polymorphism**, program membuat satu `List<LayananAC>` yang berisi tiga objek child dengan jenis layanan berbeda. Program kemudian menjalankan `tampilkanInfo()` dan `hitungBiaya()` menggunakan loop yang sama. Method yang dipanggil akan menyesuaikan dengan jenis objeknya.

Contoh output menu 6 untuk pesanan sebanyak 2 unit::

```
Cuci AC (Indoor dan Outdoor)  -> Rp200000.0   (diskon 10%: Rp180000.0)
Tambah Freon (R32)            -> Rp300000.0   (diskon 10%: Rp270000.0)
Perbaikan AC                  -> Rp450000.0   (diskon 10%: Rp405000.0)
```

---

## Bagian 3 — Penerapan Exception Handling ke Project

| Yang ditangani | Cara | Lokasi |
|----------------|------|--------|
| Input menu / pilihan / jumlah bukan angka (`NumberFormatException`) | Helper `bacaAngka()` membaca dengan `nextLine()` + `Integer.parseInt()`, di-loop dengan `try-catch` sampai valid. | `Main.bacaAngka()` |
| Data pelanggan tidak valid (nama/alamat kosong, no. HP bukan 9–15 digit) | Setter melempar `DataTidakValidException` (`throw` + `throws`), `Main` menangkap lalu meminta input ulang. | `Pelanggan`, `Main.inputDataPelanggan()` |
| Jumlah AC ≤ 0, layanan `null`, pilihan layanan tidak tersedia | Dilempar sebagai `DataTidakValidException`, ditangkap di `buatPesanan()` → pesan "Pesanan gagal". | `PesananServis`, `Main.buatPesanan()` |
| Diskon di luar 0–100 | `IllegalArgumentException` | `LayananAC.hitungBiaya(int, double)` |
| Hitung biaya sebelum layanan dipilih | `IllegalStateException` | `PesananServis.hitungTotalBiaya()` |
| Input ditutup paksa (Ctrl+D / Ctrl+Z) | `catch (NoSuchElementException)` agar program tidak crash | `Main.main()` |
| Scanner tidak tertutup | Blok `finally { input.close(); }` | `Main.main()` |

Project juga menggunakan custom exception bernama `DataTidakValidException` yang merupakan turunan dari `Exception` (checked exception). Karena itu, setiap pemanggil yang menggunakan exception ini harus menangani atau meneruskannya.

Masalah input pada versi sebelumnya juga sudah diperbaiki. Saat itu, `input.nextInt()` untuk membaca jumlah AC tidak diikuti `nextLine()`, sehingga karakter *enter* masih tertinggal di buffer. Jika pengguna memasukkan huruf, program juga bisa berhenti karena `InputMismatchException`. Sekarang pembacaan input angka dilakukan melalui `bacaAngka()`.

---

## Cara menjalankan program

```bash
cd "Project"
javac *.java
java Main
```

Untuk menjalankan salah satu soal latihan, masuk ke folder soal yang ingin dicoba. Contohnya:

```bash
cd Soal1
javac Soal1.java
java Soal1
```
