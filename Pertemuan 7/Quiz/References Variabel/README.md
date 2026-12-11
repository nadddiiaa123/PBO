# 🔗 Program Reference Variabel

## 1. Deskripsi Program
Program Reference Variabel merupakan program sederhana berbasis Java yang digunakan untuk memahami penggunaan variabel referensi dalam pemrograman. Program ini menggunakan class `Double` untuk membuat tiga objek yang menyimpan nilai desimal.

Ketiga objek tersebut kemudian dikirimkan sebagai parameter ke method `printAll()`. Method tersebut bertugas menampilkan nilai dari setiap objek menggunakan method `toString()`.

Program ini memperkenalkan konsep variabel referensi, object, pembuatan objek menggunakan keyword `new`, parameter method, dan penggunaan method `toString()`.

## 2. Fitur Program
1. **Mendeklarasikan Variabel Referensi**  
   Membuat tiga variabel referensi, yaitu `dbl1`, `dbl2`, dan `dbl3`.

2. **Membuat Objek Double**  
   Membuat tiga objek Double yang masing-masing menyimpan nilai 4.5, 7.25, dan 10.0.

3. **Mengirimkan Objek ke Method**  
   Mengirimkan ketiga variabel referensi sebagai argumen ke method `printAll()`.

4. **Menampilkan Nilai Objek**  
   Menampilkan isi dari setiap objek menggunakan method `toString()`.

## 3. Rumus dan/atau Logika yang Digunakan

**a. Deklarasi Variabel Referensi**
```java
Double dbl1, dbl2, dbl3;
```
Baris tersebut digunakan untuk mendeklarasikan tiga variabel referensi bertipe `Double`. Pada tahap deklarasi, variabel tersebut belum menunjuk ke objek tertentu.

**b. Membuat Objek Menggunakan Keyword New**
```java
dbl1 = new Double(4.5);
dbl2 = new Double(7.25);
dbl3 = new Double(10.0);
```
Keyword `new` digunakan untuk membuat objek Double. Setiap objek menyimpan nilai yang berbeda, kemudian variabel referensi digunakan untuk mengakses objek tersebut.

**c. Method printAll()**
```java
private static void printAll(Double d1, Double d2, Double d3) {
    System.out.println(d1.toString());
    System.out.println(d2.toString());
    System.out.println(d3.toString());
}
```
Method `printAll()` menerima tiga parameter bertipe `Double`. Setiap parameter digunakan untuk mengakses objek yang dikirimkan dari method `main()`, kemudian menampilkan nilainya menggunakan `toString()`.

**d. Memanggil Method**
```java
printAll(dbl1, dbl2, dbl3);
```
Baris tersebut digunakan untuk memanggil method `printAll()` dengan mengirimkan ketiga variabel referensi sebagai argumen. Java meneruskan salinan nilai referensinya, sehingga parameter method dapat mengakses objek yang sama dengan yang dirujuk oleh variabel di `main()`.

**e. Method toString()**
```java
d1.toString()
```
Method `toString()` digunakan untuk mengubah representasi nilai objek menjadi bentuk teks agar dapat ditampilkan menggunakan `System.out.println()`.

## 4. Teknologi yang Digunakan
- Bahasa Pemrograman: Java
- Class Bawaan Java: `Double`
- Konsep Pemrograman: Object, Variabel Referensi, dan Method
- Keyword Java: `new`, `private`, dan `static`
- Method: `toString()`
- Output: `System.out.println()`

## 5. Cara Menjalankan Program
1. Buka file `referencevariabel.java` menggunakan Visual Studio Code atau IDE Java lainnya.
2. Pastikan Java Development Kit (JDK) sudah terpasang.
3. Jalankan file `referencevariabel.java`.
4. Program akan membuat tiga objek Double dengan nilai yang sudah ditentukan.
5. Method `printAll()` akan dipanggil untuk menampilkan seluruh nilai objek ke terminal.

## 6. Contoh Output Program
```text
4.5
7.25
10.0
```

Output tersebut berasal dari tiga objek Double yang dibuat di dalam method `main()`. Ketiga nilai dikirimkan ke method `printAll()` dan ditampilkan secara berurutan.

## 7. Tujuan Program
Program ini dibuat untuk memahami penggunaan variabel referensi dalam bahasa Java. Melalui program ini, pengguna dapat mempelajari cara mendeklarasikan variabel referensi, membuat objek menggunakan keyword `new`, mengirimkan referensi objek sebagai parameter method, serta menampilkan nilai objek menggunakan method `toString()`.
