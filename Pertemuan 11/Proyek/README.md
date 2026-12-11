# 💊 PROGRAM APLIKASI APOTEK BERBASIS JAVA

## 1. Deskripsi Program

Program Aplikasi Apotek merupakan program berbasis Java yang digunakan untuk mengelola data obat secara sederhana. Program ini menyediakan beberapa fitur, seperti menampilkan daftar obat, menambahkan stok, melakukan penjualan, menghitung total nilai stok, serta menampilkan contoh penerapan konsep Object-Oriented Programming (OOP).

Program ini terdiri dari lima file Java yang saling berhubungan, yaitu `main_apotek.java`, `Obat.java`, `ObatBebas.java`, `ObatResep.java`, dan `Antibiotik.java`. Setiap file memiliki fungsi masing-masing dalam membangun aplikasi.

File `Obat.java` berfungsi sebagai parent class yang menyimpan data dasar obat. Sementara itu, `ObatBebas.java`, `ObatResep.java`, dan `Antibiotik.java` merupakan class turunan yang memiliki atribut tambahan sesuai jenis obat. File `main_apotek.java` menjadi bagian utama yang menjalankan menu dan seluruh proses aplikasi.

Selain pengelolaan data obat, program ini juga menerapkan konsep encapsulation, inheritance, polymorphism, parameter value dan reference, recursion, serta exception handling.

## 2. Fitur Program

Program ini memiliki beberapa fitur utama, yaitu:

1. **Lihat Obat**  
   Menampilkan daftar obat yang tersedia beserta nama, harga, dan jumlah stoknya.

2. **Tambah Stok**  
   Menambahkan jumlah stok obat berdasarkan nomor obat yang dipilih. Program juga memiliki validasi agar jumlah stok tidak menjadi negatif.

3. **Jual Obat**  
   Melakukan transaksi penjualan dengan memasukkan jumlah obat yang ingin dibeli. Program akan memeriksa ketersediaan stok, mengurangi stok setelah transaksi berhasil, serta menghitung total harga dan diskon.

4. **Total Nilai Stok**  
   Menghitung keseluruhan nilai stok obat berdasarkan hasil perkalian harga dan jumlah stok masing-masing obat. Perhitungan menggunakan konsep rekursi.

5. **Demo Value & Reference**  
   Menampilkan perbedaan parameter value dan reference. Parameter value hanya mengubah nilai salinan, sedangkan perubahan melalui objek dapat memengaruhi data objek yang sebenarnya.

6. **Demo Inheritance**  
   Menampilkan hubungan pewarisan antar-class, yaitu Obat, ObatBebas, ObatResep, dan Antibiotik. Setiap class turunan memiliki atribut tambahan yang berbeda.

7. **Demo Polymorphism**  
   Menampilkan beberapa jenis objek obat dalam satu array bertipe `Obat`. Method `tampilInfo()` akan menghasilkan informasi yang berbeda sesuai dengan jenis objek yang digunakan.

8. **Demo Exception Handling**  
   Menangani kesalahan saat pengguna memasukkan input yang tidak sesuai, seperti memasukkan huruf ketika program meminta angka, memilih nomor obat yang tidak tersedia, atau memasukkan jumlah pembelian yang tidak valid.

9. **Keluar**  
   Mengakhiri program ketika pengguna memilih menu keluar.

## 3. Struktur File dan Fungsi Class

Program terdiri dari lima file Java dengan fungsi sebagai berikut.

### a. Obat.java

Class `Obat` merupakan parent class yang menjadi dasar untuk seluruh jenis obat. Class ini memiliki tiga atribut utama, yaitu:
- `nama` untuk menyimpan nama obat.
- `harga` untuk menyimpan harga obat.
- `stok` untuk menyimpan jumlah stok obat.

Atribut tersebut menggunakan access modifier `private` sehingga tidak dapat diakses secara langsung dari luar class. Untuk mengambil dan mengubah data, digunakan getter dan setter.

Class ini juga memiliki method `tampilInfo()` yang nantinya dapat di-override oleh class turunannya.

### b. ObatBebas.java

Class `ObatBebas` merupakan child class yang mewarisi class `Obat` menggunakan keyword `extends`.

Selain mendapatkan atribut nama, harga, dan stok dari parent class, class ini memiliki atribut tambahan berupa `kegunaan` untuk menyimpan informasi manfaat obat.

Class ini menggunakan constructor `super()` untuk memanggil constructor dari parent class. Method `tampilInfo()` juga di-override untuk menambahkan informasi kegunaan obat.

### c. ObatResep.java

Class `ObatResep` merupakan child class yang juga mewarisi class `Obat`.

Class ini memiliki atribut tambahan berupa `dosisMg` yang digunakan untuk menyimpan informasi dosis obat dalam satuan miligram.

Sama seperti `ObatBebas`, class ini menggunakan `super()` untuk memanggil constructor parent class dan melakukan override terhadap method `tampilInfo()` agar informasi dosis ikut ditampilkan.

### d. Antibiotik.java

Class `Antibiotik` merupakan turunan dari class `ObatResep`. Dengan demikian, class ini juga mendapatkan atribut dan method dari class `Obat`.

Class ini memiliki atribut tambahan berupa `lamaHari` untuk menyimpan informasi lama penggunaan obat dalam satuan hari.

Method `tampilInfo()` di-override kembali untuk menampilkan informasi tambahan berupa lama penggunaan antibiotik.

### e. main_apotek.java

File `main_apotek.java` merupakan file utama yang menjalankan aplikasi. Di dalamnya terdapat method untuk menampilkan menu, menampilkan data obat, menambah stok, melakukan penjualan, menghitung nilai stok, serta menjalankan demonstrasi konsep OOP.

File ini juga mengatur proses input pengguna menggunakan `Scanner` dan menangani kesalahan menggunakan exception handling.

## 4. Rumus dan/atau Logika yang Digunakan

**a. Menghitung Total Harga**
```java
return harga * jumlah;
```
Digunakan untuk menghitung total harga pembelian dengan mengalikan harga satuan obat dan jumlah obat yang dibeli.

**b. Menghitung Diskon**
```java
return (jumlah >= 10) ? total * 10 / 100 : 0;
```
Program memberikan diskon sebesar 10% apabila pengguna membeli obat sebanyak 10 atau lebih. Jika jumlah pembelian kurang dari 10, maka tidak mendapatkan diskon.

**c. Menghitung Total Pembayaran**
```java
total - diskon
```
Digunakan untuk mendapatkan jumlah pembayaran setelah total harga dikurangi dengan diskon.

**d. Menambahkan Stok**
```java
o.setStok(o.getStok() + jumlah);
```
Jumlah stok baru diperoleh dari stok sebelumnya ditambah dengan jumlah stok yang dimasukkan oleh pengguna.

**e. Mengurangi Stok**
```java
o.setStok(o.getStok() - jumlah);
```
Digunakan untuk mengurangi stok obat sesuai dengan jumlah yang berhasil dibeli.

**f. Menghitung Total Nilai Stok dengan Rekursi**
```java
if (n == 0) return 0;

return d[n - 1].getHarga() * d[n - 1].getStok()
    + hitungNilaiStok(d, n - 1);
```
Program menghitung nilai stok setiap obat dengan mengalikan harga dan jumlah stok. Method `hitungNilaiStok()` akan memanggil dirinya sendiri sampai seluruh data obat selesai dihitung. Kondisi `n == 0` digunakan sebagai kondisi berhenti agar proses rekursi tidak berjalan terus-menerus.

**g. Menaikkan Harga dengan Parameter Value**
```java
public static void naikHargaValue(int x) {
    x = x + 1000;
}
```
Nilai harga hanya ditambahkan pada variabel salinan. Perubahan tersebut tidak memengaruhi harga asli yang tersimpan pada objek obat.

**h. Menaikkan Harga dengan Parameter Reference**
```java
public static void naikHargaReference(Obat o) {
    o.setHarga(o.getHarga() + 1000);
}
```
Method menerima objek obat dan mengubah harga melalui setter. Perubahan tersebut memengaruhi data objek yang sebenarnya sehingga harga obat bertambah Rp1.000.

**i. Validasi Stok**
```java
if (s < 0) {
    throw new IllegalArgumentException("Stok tidak boleh negatif!");
}
```
Digunakan untuk mencegah jumlah stok menjadi negatif. Jika stok yang akan disimpan kurang dari nol, program akan menghasilkan exception.

**j. Validasi Jumlah Pembelian**
```java
if (jumlah <= 0) {
    throw new Exception("Jumlah beli harus lebih dari 0!");
}

if (jumlah > o.getStok()) {
    throw new Exception("Stok tidak cukup!");
}
```
Digunakan untuk memastikan jumlah pembelian lebih dari nol dan tidak melebihi stok yang tersedia.

**k. Penerapan Inheritance**
```java
public class ObatBebas extends Obat
```
Keyword `extends` digunakan untuk menunjukkan bahwa class `ObatBebas` mewarisi atribut dan method dari class `Obat`. Konsep pewarisan yang sama juga diterapkan pada class `ObatResep` dan `Antibiotik`.

**l. Penerapan Polymorphism**
```java
daftar[i].tampilInfo();
```
Method yang sama, yaitu `tampilInfo()`, dapat menghasilkan tampilan berbeda sesuai dengan jenis objek yang digunakan. Hal ini terjadi karena setiap class turunan melakukan override terhadap method tersebut.

**m. Penerapan Exception Handling**
Program menggunakan beberapa jenis exception handling, yaitu:
- `try` untuk menjalankan kode yang berpotensi menghasilkan kesalahan.
- `catch` untuk menangkap dan menangani kesalahan.
- `finally` untuk menjalankan perintah setelah proses try-catch selesai.
- `throw` untuk menghasilkan exception secara langsung.
- `throws` untuk menyatakan bahwa suatu method dapat menghasilkan exception.

## 5. Teknologi yang Digunakan

- **Bahasa Pemrograman:** Java
- **Library:** `java.util.Scanner`
- **Library Exception:** `java.util.InputMismatchException`
- **Konsep OOP:** Class, Object, Constructor, Encapsulation, Inheritance, dan Polymorphism.
- **Konsep Tambahan:** Array, Method, Getter, Setter, Parameter Value, Parameter Reference, Recursion, dan Exception Handling.
- **Keyword Java:** `private`, `public`, `static`, `extends`, `super`, `this`, `return`, `try`, `catch`, `finally`, `throw`, dan `throws`.

## 6. Cara Menjalankan Program

1. Pastikan Java Development Kit (JDK) sudah terpasang di komputer.
2. Buka Visual Studio Code atau IDE Java lainnya.
3. Buat satu folder proyek dan masukkan kelima file Java ke dalam folder yang sama:
   - `main_apotek.java`
   - `Obat.java`
   - `ObatBebas.java`
   - `ObatResep.java`
   - `Antibiotik.java`
4. Buka terminal pada folder proyek.
5. Compile seluruh file Java dengan perintah:

```bash
javac *.java
```

6. Jalankan program utama menggunakan perintah:

```bash
java main_apotek
```

7. Setelah program berjalan, menu utama aplikasi apotek akan ditampilkan.
8. Masukkan nomor menu sesuai fitur yang ingin digunakan.
9. Pilih menu `0` untuk mengakhiri program.

## 7. Contoh Output Program

**a. Tampilan Menu Utama**
```text
=== APOTEK ===
1. Lihat obat
2. Tambah stok
3. Jual obat
4. Total nilai stok
5. Demo value & reference
6. Demo inheritance
7. Demo polymorphism
8. Demo exception handling
0. Keluar
Pilih:
```

**b. Menampilkan Daftar Obat**
```text
1. Paracetamol | Rp5000 | stok 100
2. Amoxicillin | Rp12000 | stok 50
3. Vitamin C | Rp25000 | stok 5
4. Dexametason | Rp10000 | stok 150
```

**c. Contoh Penjualan Obat**
```text
Nomor obat (1-4): 1
Jumlah beli: 10
Total: Rp50000 | Diskon: Rp5000 | Bayar: Rp45000
```

**d. Contoh Demo Inheritance**
```text
=== Obat Bebas ===
Nama     : Paracetamol Sirup
Harga    : Rp15000
Stok     : 20
Kegunaan : Demam

=== Obat Resep ===
Nama     : Dexametason
Harga    : Rp10000
Dosis    : 5 mg

=== Antibiotik ===
Nama     : Amoxicillin
Harga    : Rp12000
Dosis    : 500 mg
Lama     : 7 hari
```

**e. Contoh Demo Polymorphism**
```text
--- Obat 1 ---
Nama     : Paracetamol
Harga    : Rp5000
Stok     : 100

--- Obat 2 ---
Nama     : Paracetamol Sirup
Harga    : Rp15000
Stok     : 20
Kegunaan : Demam

--- Obat 3 ---
Nama     : Dexametason
Harga    : Rp10000
Stok     : 150
Dosis    : 5 mg

--- Obat 4 ---
Nama     : Amoxicillin
Harga    : Rp12000
Stok     : 50
Dosis    : 500 mg
Lama     : 7 hari
```

**f. Contoh Demo Exception Handling**
```text
Nomor obat (1-4): 1
Obat dipilih: Paracetamol
Jumlah beli: 0
Terjadi exception : java.lang.Exception
Pesan            : Jumlah beli harus lebih dari 0!
Proses demo exception selesai.
```

**g. Menghitung Total Nilai Stok**
```text
Total nilai stok: Rp4625000
```
Nilai tersebut merupakan total nilai stok awal seluruh obat sebelum terjadi transaksi atau perubahan harga.

## 8. Tujuan Program

Program ini dibuat untuk menerapkan konsep pemrograman berorientasi objek menggunakan bahasa Java melalui studi kasus aplikasi apotek. Melalui program ini, pengguna dapat memahami cara membuat class dan object, mengatur akses atribut menggunakan encapsulation, serta menerapkan inheritance untuk membentuk beberapa jenis obat dengan karakteristik yang berbeda.

Selain itu, program ini bertujuan untuk memahami penerapan polymorphism melalui method overriding, penggunaan parameter value dan reference, serta perhitungan menggunakan rekursi. Penerapan exception handling juga digunakan untuk mempelajari cara menangani kesalahan input dan menjaga agar proses program dapat berjalan dengan lebih teratur.
