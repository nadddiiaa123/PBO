# 📐 Program Menghitung Luas Segitiga

## 1. Deskripsi Program
Program Menghitung Luas Segitiga merupakan program sederhana berbasis Java yang digunakan untuk menghitung luas segitiga berdasarkan nilai alas dan tinggi yang sudah ditentukan di dalam program.

Program ini menerapkan penggunaan method dengan parameter dan nilai kembalian (`return`). Method `luasSegitiga()` menerima dua parameter, yaitu alas dan tinggi, kemudian melakukan perhitungan luas segitiga dan mengembalikan hasilnya ke method `main()`.

## 2. Fitur Program
1. **Menentukan Alas Segitiga**  
   Menyimpan nilai alas segitiga sebesar 8.

2. **Menentukan Tinggi Segitiga**  
   Menyimpan nilai tinggi segitiga sebesar 5.

3. **Menghitung Luas Segitiga**  
   Menghitung luas menggunakan method `luasSegitiga()` berdasarkan nilai alas dan tinggi.

4. **Menampilkan Hasil Perhitungan**  
   Menampilkan nilai alas, tinggi, dan hasil luas segitiga ke terminal.

## 3. Rumus dan/atau Logika yang Digunakan

**a. Rumus Luas Segitiga**
```java
temp = 0.5 * alas * tinggi;
```
Rumus tersebut digunakan untuk menghitung luas segitiga dengan mengalikan setengah, nilai alas, dan nilai tinggi.

**b. Method dengan Parameter**
```java
public static double luasSegitiga(double alas, double tinggi)
```
Method `luasSegitiga()` memiliki dua parameter bertipe `double`, yaitu `alas` dan `tinggi`. Nilai tersebut diterima dari method `main()` untuk digunakan dalam proses perhitungan.

**c. Variabel Lokal**
```java
double temp;
```
Variabel `temp` merupakan variabel lokal yang hanya digunakan di dalam method `luasSegitiga()`. Variabel ini berfungsi untuk menyimpan hasil perhitungan luas segitiga sementara.

**d. Mengembalikan Nilai dengan Return**
```java
return temp;
```
Keyword `return` digunakan untuk mengirimkan hasil perhitungan dari method `luasSegitiga()` kembali ke method `main()` agar dapat disimpan dan ditampilkan.

**e. Memanggil Method**
```java
luas = luasSegitiga(a, t);
```
Baris tersebut digunakan untuk memanggil method `luasSegitiga()` dengan mengirimkan nilai variabel `a` dan `t` sebagai argumen. Hasil perhitungan kemudian disimpan ke dalam variabel `luas`.

## 4. Teknologi yang Digunakan
- Bahasa Pemrograman: Java
- Tipe Data: `double`
- Konsep Pemrograman: Method, Parameter, Variabel Lokal, dan Return
- Output: `System.out.println()`

## 5. Cara Menjalankan Program
1. Buka file `simplevariabel.java` menggunakan Visual Studio Code atau IDE Java lainnya.
2. Pastikan Java Development Kit (JDK) sudah terpasang.
3. Jalankan file `simplevariabel.java`.
4. Program akan memproses perhitungan luas segitiga menggunakan nilai alas 8 dan tinggi 5.
5. Hasil perhitungan akan ditampilkan melalui terminal.

## 6. Contoh Output Program
```text
Luas segitiga dengan alas 8.0 dan tinggi 5.0 adalah 20.0
```

Hasil tersebut diperoleh dari perhitungan:

Luas = 0,5 × 8 × 5 = 20

## 7. Tujuan Program
Program ini dibuat untuk memahami penggunaan method dalam bahasa Java, khususnya method yang memiliki parameter dan mengembalikan nilai menggunakan `return`. Selain itu, program ini membantu memahami cara mengirimkan nilai dari method `main()` ke method lain, menggunakan variabel lokal, serta menyimpan hasil perhitungan untuk ditampilkan kembali.
