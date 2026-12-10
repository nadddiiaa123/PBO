# 🔍 PROGRAM PEMERIKSAAN DUA BILANGAN

## 1. Deskripsi Program
Program ini merupakan aplikasi sederhana berbasis Java yang digunakan untuk melakukan pemeriksaan terhadap dua bilangan yang telah ditentukan di dalam program. Terdapat dua variabel, yaitu a dengan nilai 3 dan b dengan nilai 20. Program melakukan pemeriksaan terhadap masing-masing bilangan menggunakan struktur percabangan if-else. Variabel a diperiksa apakah nilainya lebih kecil dari 10, sedangkan variabel b diperiksa apakah nilainya lebih kecil dari 15. Berdasarkan hasil pemeriksaan tersebut, program akan menampilkan keterangan mengenai posisi masing-masing bilangan terhadap nilai pembandingnya.

## 2. Fitur Program
Program ini memiliki beberapa fitur utama, yaitu:
- Menggunakan dua variabel bilangan dengan nilai yang sudah ditentukan.
- Memeriksa nilai variabel pertama terhadap angka 10.
- Memeriksa nilai variabel kedua terhadap angka 15.
- Menggunakan percabangan if-else untuk menentukan hasil pemeriksaan.
- Menampilkan keterangan apakah nilai variabel lebih kecil atau lebih besar dari nilai pembanding.

## 3. Logika yang Digunakan

**Deklarasi Variabel**
```java
int a = 3, b = 20;
```
Program menggunakan dua variabel bertipe integer, yaitu a yang memiliki nilai 3 dan b yang memiliki nilai 20.

**Pemeriksaan Variabel a**
```java
if(a < 10){
    System.out.println(a +" lebih kecil dari 10");
}
else{
    System.out.println(a +" lebih besar dari 10");
}
```
Program memeriksa apakah nilai a lebih kecil dari 10. Jika kondisi terpenuhi, program menampilkan keterangan lebih kecil dari 10. Jika tidak, program menampilkan keterangan lebih besar dari 10.

**Pemeriksaan Variabel b**
```java
if(b < 15){
    System.out.println(b+ " lebih kecil dari 15");
}
else{
    System.out.println(b +" lebih besar dari 15");
}
```
Program melakukan pemeriksaan yang sama terhadap variabel b, tetapi menggunakan angka 15 sebagai nilai pembanding.

## 4. Teknologi yang Digunakan
- Bahasa Pemrograman: Java
- Tipe Data: int
- Variabel: a dan b
- Percabangan: if dan else
- Operator: Perbandingan (<)
- Output: System.out.println()

## 5. Cara Menjalankan Program
1. Pastikan Java Development Kit (JDK) sudah terinstal di komputer.
2. Buka file `pertemuan3pbo_BilanganTerbesarDariDuaBilangan.java` menggunakan Visual Studio Code atau IDE Java lainnya.
3. Jalankan program melalui terminal atau fitur Run pada IDE.
4. Program akan menggunakan nilai variabel a dan b yang sudah ditentukan di dalam codingan.
5. Program akan memeriksa variabel a terhadap angka 10.
6. Selanjutnya, program akan memeriksa variabel b terhadap angka 15.
7. Hasil pemeriksaan kedua variabel akan ditampilkan pada layar.

## 6. Contoh Output Program

```text
Bilangan terbesar diantara dua bilangan
3 lebih kecil dari 10
20 lebih besar dari 15
```

## 7. Tujuan Program
Program ini dibuat untuk memahami penerapan struktur percabangan if-else dalam bahasa pemrograman Java. Konsep yang digunakan meliputi deklarasi variabel, tipe data integer, operator perbandingan, serta penggunaan kondisi untuk menentukan keluaran program. Melalui program ini, pengguna dapat mempelajari bagaimana Java melakukan pemeriksaan terhadap nilai suatu variabel berdasarkan batas angka yang telah ditentukan.

💡 Catatan: Meskipun judul program menggunakan nama Bilangan Terbesar dari Dua Bilangan, codingan saat ini sebenarnya belum membandingkan variabel a dan b secara langsung untuk menentukan bilangan terbesar. Program hanya memeriksa masing-masing variabel terhadap angka pembanding yang berbeda.
