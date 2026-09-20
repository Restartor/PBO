# Materi Java Dasar

Setiap file adalah contoh program mandiri. Nama file menunjukkan urutan materi:

1. `MateriPrintDanVariabel.java` - print, variabel, dan tipe data
2. `MateriInputDanOperator.java` - Scanner dan operator aritmatika
3. `MateriPercabangan.java` - if, else if, else, dan switch
4. `MateriPerulangan.java` - for, while, do while, break, dan continue
5. `MateriArrayDanString.java` - array, foreach, dan String
6. `MateriMethod.java` - method, parameter, return, dan void
7. `MateriArrayListDanTryCatch.java` - ArrayList dan try-catch
8. `MateriKonversiDanCasting.java` - casting dan konversi tipe data
9. `MateriOOPMahasiswa.java` - class, object, constructor, dan access modifier

## Menjalankan

Dari folder utama project (`PBO`), kompilasi dan jalankan salah satu file:

```powershell
javac -d . belajar\MateriPrintDanVariabel.java
java belajar.MateriPrintDanVariabel
```

Untuk mengompilasi semua contoh:

```powershell
javac -d . belajar\*.java
```

Jalankan contoh lain dengan pola yang sama, misalnya:

```powershell
java belajar.MateriPercabangan
```

File `.class` hasil kompilasi tidak perlu disimpan ke repository dan dapat dihapus dengan:

```powershell
Remove-Item belajar\*.class
```