# 💊 Program Aplikasi Apotek dengan Konsep Inheritance

## 1. Deskripsi Program
Program Aplikasi Apotek merupakan program berbasis Java yang digunakan untuk mengelola data obat sederhana. Program ini menyediakan fitur untuk menampilkan daftar obat, menambahkan stok, melakukan penjualan obat, menghitung total nilai stok, serta menunjukkan perbedaan penggunaan parameter value dan reference.

Selain fitur pengelolaan obat, program ini juga menerapkan konsep Object-Oriented Programming (OOP), khususnya inheritance atau pewarisan. Konsep tersebut digunakan untuk membuat beberapa jenis obat dengan karakteristik yang berbeda, seperti obat bebas, obat resep, dan antibiotik. Setiap jenis obat memiliki data tambahan yang diwariskan melalui hubungan antar-class.

## 2. Fitur Program
Program ini memiliki beberapa fitur utama, yaitu:

1. **Lihat Obat**  
   Menampilkan daftar obat yang tersedia beserta nama, harga, dan jumlah stoknya.

2. **Tambah Stok**  
   Menambahkan jumlah stok obat berdasarkan nomor obat yang dipilih oleh pengguna.

3. **Jual Obat**  
   Melakukan transaksi penjualan dengan memasukkan jumlah obat yang ingin dibeli. Program akan mengurangi stok secara otomatis dan menghitung total harga yang harus dibayar.

4. **Total Nilai Stok**  
   Menghitung keseluruhan nilai stok obat berdasarkan hasil perkalian harga dan jumlah stok setiap obat.

5. **Demo Value & Reference**  
   Menunjukkan perbedaan parameter value dan reference. Parameter value hanya mengubah nilai salinan, sedangkan parameter reference dapat mengubah data objek yang sebenarnya.

6. **Demo Inheritance**  
   Menampilkan penerapan konsep pewarisan antar-class. Program memiliki tiga jenis objek, yaitu Obat Bebas, Obat Resep, dan Antibiotik. Setiap class memiliki data tambahan yang berbeda sesuai dengan jenis obatnya.

7. **Keluar**  
   Mengakhiri program setelah pengguna memilih menu keluar.

## 3. Rumus dan/atau Logika yang Digunakan

**a. Menghitung Total Harga**
```java
return harga * jumlah;
```
Digunakan untuk menghitung total harga pembelian obat dengan mengalikan harga satuan obat dengan jumlah yang dibeli.

**b. Menghitung Diskon**
```java
return (jumlah >= 10) ? total * 10 / 100 : 0;
```
Program memberikan diskon sebesar 10% apabila pengguna membeli obat sebanyak 10 atau lebih. Jika jumlah pembelian kurang dari 10, maka tidak mendapatkan diskon.

**c. Menghitung Total Pembayaran**
```java
total - diskon
```
Digunakan untuk mendapatkan jumlah pembayaran setelah total harga dikurangi dengan diskon yang diperoleh.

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
return d[n - 1].getHarga() * d[n - 1].getStok() + hitungNilaiStok(d, n - 1);
```
Program menghitung nilai stok setiap obat dengan mengalikan harga dan jumlah stok. Proses tersebut dilakukan melalui pemanggilan method `hitungNilaiStok()` secara berulang sampai seluruh data obat selesai dihitung.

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

**i. Penerapan Inheritance (Pewarisan)**

Program menggunakan beberapa class yang saling berhubungan melalui pewarisan.

- **Class Obat:** Menjadi parent class yang memiliki data nama, harga, dan stok.
- **Class ObatBebas:** Mewarisi class Obat dan memiliki data tambahan berupa kegunaan.
- **Class ObatResep:** Mewarisi class Obat dan memiliki data tambahan berupa dosis dalam miligram.
- **Class Antibiotik:** Mewarisi class ObatResep sehingga juga mendapatkan data dari class Obat, serta memiliki data tambahan berupa lama penggunaan dalam hari.

Pewarisan dilakukan menggunakan keyword `extends`, sedangkan keyword `super` digunakan untuk memanggil constructor dari parent class.

## 4. Teknologi yang Digunakan
- **Bahasa Pemrograman:** Java
- **Input:** Scanner
- **Konsep Pemrograman:** Object-Oriented Programming (OOP)
- **Konsep OOP yang Digunakan:** Class, Object, Constructor, Encapsulation, Getter, Setter, dan Inheritance
- **Konsep Tambahan:** Array, Percabangan, Perulangan, Method, Parameter Value, Parameter Reference, dan Rekursi
- **Keyword Java:** `extends` dan `super`

## 5. Cara Menjalankan Program
1. Buka file `projek8pbo.java` menggunakan aplikasi Visual Studio Code atau IDE Java lainnya.
2. Pastikan Java Development Kit (JDK) sudah terpasang.
3. Jalankan program melalui terminal atau fitur Run pada IDE.
4. Setelah program berjalan, menu utama aplikasi apotek akan ditampilkan.
5. Masukkan nomor menu sesuai fitur yang ingin digunakan.
6. Ikuti instruksi yang muncul pada terminal.
7. Pilih menu `0` untuk mengakhiri program.

## 6. Contoh Output Program

**a. Tampilan Menu Utama**
```text
=== APOTEK ===
1. Lihat obat
2. Tambah stok
3. Jual obat
4. Total nilai stok
5. Demo value & reference
6. Demo inheritance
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

**d. Contoh Demo Value & Reference**
```text
Nomor obat (1-4): 1
Value: Rp5000 (tidak berubah)
Reference: Rp6000 (berubah)
```

**e. Contoh Demo Inheritance**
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

**f. Menghitung Total Nilai Stok**
```text
Total nilai stok: Rp4625000
```
Nilai tersebut merupakan total nilai stok awal seluruh obat sebelum ada transaksi atau perubahan harga.

## 7. Tujuan Program
Program ini dibuat untuk menerapkan konsep pemrograman berorientasi objek menggunakan bahasa Java melalui studi kasus aplikasi apotek. Program ini juga bertujuan untuk memahami penggunaan class, object, constructor, encapsulation, getter, setter, serta penerapan parameter value dan reference.

Selain itu, program ini memperkenalkan konsep inheritance melalui hubungan antara parent class dan child class. Dengan adanya class Obat, ObatBebas, ObatResep, dan Antibiotik, pengguna dapat memahami bagaimana sebuah class dapat mewariskan atribut dan method kepada class turunannya. Penggunaan rekursi juga diterapkan untuk menghitung total nilai stok obat secara bertahap.
