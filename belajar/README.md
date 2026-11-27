# ☕ Java Kuliah Pack — VS Code Snippets

Kumpulan **Java snippets untuk VS Code** yang dibuat untuk membantu coding tugas, praktikum, dan latihan dasar Java.

Snippet dibagi menjadi 2 kategori:

* 🔹 **Basic Syntax** → struktur dasar Java yang masih kosong dan fleksibel.
* 📦 **Template** → blok kode yang sudah diisi dan siap dimodifikasi.

## 📁 Struktur Snippet

### 🔹 Basic Syntax

Basic Syntax digunakan ketika ingin menulis kode dari struktur dasarnya sendiri.

| Prefix        | Kegunaan                   |
| ------------- | -------------------------- |
| `spvm`        | Main method                |
| `sout`        | `System.out.print()`       |
| `soutln`      | `System.out.println()`     |
| `scanner`     | Membuat Scanner            |
| `inputstr`    | Input String               |
| `inputint`    | Input integer              |
| `inputdouble` | Input double               |
| `ifelse`      | If + else                  |
| `ifelif`      | If + else if + else        |
| `nestedif`    | Nested if                  |
| `switch`      | Switch case                |
| `fori`        | For loop dengan index      |
| `forarray`    | For loop untuk array       |
| `foreach`     | Enhanced for loop          |
| `whileloop`   | While loop                 |
| `dowhile`     | Do-while loop              |
| `array`       | Deklarasi array            |
| `arraylist`   | Deklarasi ArrayList        |
| `method`      | Method dengan return value |
| `methodvoid`  | Void method                |
| `class`       | Membuat class              |
| `constructor` | Membuat constructor        |
| `trycatch`    | Try-catch                  |

> Prefix pada kategori Basic dibuat singkat supaya cepat diketik saat coding.

---

### 📦 Ready-to-Use Template

Template digunakan ketika ingin langsung mendapatkan **blok kode yang sudah memiliki contoh alur**.

| Prefix          | Kegunaan                          |
| --------------- | --------------------------------- |
| `tplprogram`    | Template program Java dasar       |
| `tplinput`      | Input String, integer, dan double |
| `tplinputmulti` | Input data mahasiswa              |
| `tplmenu`       | Menu switch siap pakai            |
| `tplarray`      | Input array dari user             |
| `tplsum`        | Menghitung total array            |
| `tplavg`        | Menghitung rata-rata array        |
| `tplmaxmin`     | Mencari nilai maksimum & minimum  |
| `tplcalc`       | Kalkulator sederhana              |

> Semua Template menggunakan awalan `tpl` agar mudah dibedakan dari Basic Syntax.

---

## 🚀 Cara Menggunakan

1. Buka file Java (`.java`) di VS Code.
2. Ketik prefix snippet.
3. Tekan `Ctrl + Space`.
4. Pilih snippet yang diinginkan.
5. Tekan `Enter`.
6. Gunakan `Tab` untuk berpindah antar placeholder.

### Contoh Basic Syntax

Ketik:

```text
ifelse
```

Kemudian:

```text
Ctrl + Space → Enter
```

Hasil:

```java
if (kondisi) {
    // kode
} else {
    // kode
}
```

---

### Contoh Template

Ketik:

```text
tplinput
```

Kemudian pilih snippet.

Hasilnya akan berupa blok input yang sudah disiapkan:

```java
Scanner input = new Scanner(System.in);

System.out.print("Masukkan nama: ");
String nama = input.nextLine();

System.out.print("Masukkan umur: ");
int umur = input.nextInt();

System.out.print("Masukkan nilai: ");
double nilai = input.nextDouble();
```

Tinggal ubah nama variabel, pesan input, atau tipe data sesuai kebutuhan.

---

## 🧠 Perbedaan Basic vs Template

| Basic Syntax               | Template                    |
| -------------------------- | --------------------------- |
| Struktur dasar             | Blok kode siap pakai        |
| Lebih fleksibel            | Lebih cepat                 |
| Cocok untuk belajar syntax | Cocok untuk tugas/praktikum |
| Placeholder lebih banyak   | Contoh kode sudah tersedia  |
| Awalan normal              | Awalan `tpl`                |

### Contoh

**Basic:**

```text
fori
```

Memberikan struktur loop:

```java
for (int i = 0; i < jumlah; i++) {
    // kode
}
```

**Template:**

```text
tplarray
```

Memberikan satu blok lengkap untuk:

```text
input jumlah data
        ↓
membuat array
        ↓
input setiap data
        ↓
menampilkan data
```

---

## 📦 Total Snippet

**32 Java Snippets**

* 🔹 23 Basic Syntax
* 📦 9 Template

---

## 🛠️ File

```text
java.json
README.md
```

`java.json` berisi seluruh snippet yang digunakan oleh Java Kuliah Pack.

---

## 🎓 Tujuan

Java Kuliah Pack dibuat supaya proses coding Java di VS Code menjadi lebih cepat tanpa menghilangkan pemahaman terhadap syntax dasar.

**Basic Syntax → memahami dan menyusun kode**

**Template → mempercepat pengerjaan kode**

---

## 👨‍💻 Usage

Cocok digunakan untuk:

* Praktikum Java
* Tugas kuliah
* Latihan algoritma
* Latihan Array
* Latihan OOP
* Program sederhana berbasis console

---

**Java Kuliah Pack**
*Basic syntax when you want to learn. Templates when you want to build faster.*
