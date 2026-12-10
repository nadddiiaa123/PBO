# PROGRAM SISTEM APOTEK SEDERHANA

## 1. Deskripsi Program
Program ini merupakan aplikasi sederhana berbasis Java yang digunakan untuk mengelola data obat pada sebuah apotek. Program menyediakan beberapa fitur, yaitu melihat daftar obat, memproses obat yang terjual, dan menambahkan stok obat. Setiap obat memiliki informasi berupa nama, harga, dan jumlah stok. Program juga dilengkapi dengan perhitungan total pembayaran serta pemberian diskon sebesar 10% apabila pelanggan membeli minimal 2 obat. Seluruh proses dilakukan melalui menu pilihan yang dapat diakses oleh pengguna.

## 2. Fitur Program
Program ini memiliki beberapa fitur utama, yaitu:
- Menampilkan daftar obat beserta harga dan jumlah stok yang tersedia.
- Memproses transaksi penjualan obat.
- Menghitung total pembayaran berdasarkan harga dan jumlah obat yang dibeli.
- Memberikan diskon sebesar 10% untuk pembelian minimal 2 obat.
- Mengurangi stok obat secara otomatis setelah transaksi berhasil.
- Menambahkan jumlah stok obat sesuai input pengguna.
- Melakukan validasi terhadap input nomor obat dan jumlah pembelian.
- Menampilkan pesan apabila stok obat tidak mencukupi.
- Menyediakan menu keluar untuk mengakhiri program.

## 3. Data dan Perhitungan yang Digunakan

**Data Obat**

Program memiliki 4 jenis obat yang disimpan menggunakan array, yaitu:
- Paracetamol dengan harga Rp5.000 dan stok 100.
- Amoxicillin dengan harga Rp12.000 dan stok 50.
- Vitamin_C dengan harga Rp25.000 dan stok 30.
- Dexametason dengan harga Rp10.000 dan stok 150.

**Perhitungan Total Pembayaran**

```java
total = hargaSatuan * jumlah;
```

**Perhitungan Diskon**

```java
if (jumlah >= 2) {
    total = total * 0.9;
}
```

Diskon sebesar 10% diberikan apabila jumlah pembelian minimal 2 obat. Hasil pembayaran kemudian dibulatkan menggunakan Math.round().

## 4. Teknologi yang Digunakan
- Bahasa Pemrograman: Java
- Library: java.util.Scanner
- Tipe Data: String, int, double, dan long
- Struktur Data: Array
- Input: Scanner
- Percabangan: if-else dan switch-case
- Perulangan: for dan do-while
- Method: tampilObat() dan hitungBayar()
- Pembulatan Angka: Math.round()
- Output: System.out.println() dan System.out.print()

## 5. Cara Menjalankan Program
1. Pastikan Java Development Kit (JDK) sudah terinstal di komputer.
2. Buka file `projek3pbo.java` menggunakan Visual Studio Code atau IDE Java lainnya.
3. Jalankan program melalui terminal atau fitur Run pada IDE.
4. Program akan menampilkan menu utama apotek.
5. Pilih menu 1 untuk melihat daftar obat yang tersedia.
6. Pilih menu 2 untuk melakukan transaksi penjualan obat dengan memasukkan nomor obat dan jumlah pembelian.
7. Pilih menu 3 untuk menambahkan stok obat dengan memasukkan nomor obat dan jumlah stok yang ingin ditambahkan.
8. Pilih menu 0 untuk keluar dari program.
9. Program akan terus menampilkan menu utama selama pengguna belum memilih menu keluar.

## 6. Contoh Output Program

```text
=== APOTEK ===
1. Lihat obat
2. Obat yang terjual
3. Tambah stok
0. Keluar
Pilih: 1

1. Paracetamol | Rp5000 | stok 100
2. Amoxicillin | Rp12000 | stok 50
3. Vitamin_C | Rp25000 | stok 30
4. Dexametason | Rp10000 | stok 150

=== APOTEK ===
1. Lihat obat
2. Obat yang terjual
3. Tambah stok
0. Keluar
Pilih: 2

Nomor obat (1-4): 1
Jumlah beli: 2
Bayar: Rp9000

=== APOTEK ===
1. Lihat obat
2. Obat yang terjual
3. Tambah stok
0. Keluar
Pilih: 0

Selesai.
```

## 7. Tujuan Program
Program ini dibuat untuk menerapkan konsep dasar pemrograman Java dalam pembuatan sistem pengelolaan data obat sederhana. Konsep yang digunakan meliputi penggunaan variabel, array, method, input menggunakan Scanner, percabangan if-else dan switch-case, serta perulangan for dan do-while. Selain itu, program ini juga menerapkan validasi input, pengolahan data stok, perhitungan transaksi, dan pemberian diskon secara otomatis. Melalui program ini, pengguna dapat memahami bagaimana beberapa konsep dasar Java digabungkan untuk membuat aplikasi sederhana yang memiliki fungsi pengelolaan data dan transaksi.
