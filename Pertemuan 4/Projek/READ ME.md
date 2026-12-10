# 💊 PROGRAM SISTEM PENGELOLAAN APOTEK

## 1. Deskripsi Program
Program ini merupakan aplikasi sederhana berbasis Java yang digunakan untuk mengelola data obat pada sebuah apotek. Program menyediakan beberapa fitur pengelolaan, mulai dari melihat daftar obat, menambahkan stok obat, melakukan transaksi penjualan, hingga menghitung total nilai seluruh stok obat yang tersedia. Setiap obat memiliki informasi berupa nama, harga, dan jumlah stok yang disimpan menggunakan array. Program juga dilengkapi dengan perhitungan total pembayaran dan pemberian diskon sebesar 10% apabila jumlah pembelian mencapai minimal 10 obat. Selain itu, program menggunakan beberapa method untuk memisahkan proses pengolahan data sehingga setiap fungsi memiliki tugas masing-masing.

## 2. Fitur Program
Program ini memiliki beberapa fitur utama, yaitu:
- Menampilkan daftar obat beserta harga dan jumlah stok yang tersedia.
- Menambahkan jumlah stok obat sesuai input pengguna.
- Melakukan transaksi penjualan obat berdasarkan nomor dan jumlah pembelian.
- Menghitung total harga berdasarkan harga satuan dan jumlah obat yang dibeli.
- Memberikan diskon sebesar 10% apabila pembelian mencapai minimal 10 obat.
- Mengurangi stok secara otomatis setelah transaksi penjualan berhasil.
- Melakukan validasi terhadap nomor obat dan jumlah pembelian.
- Menghitung total nilai seluruh stok obat berdasarkan harga dan jumlah stok masing-masing.
- Menyediakan menu keluar untuk mengakhiri program.

## 3. Data dan Perhitungan yang Digunakan

**Data Obat**

Program memiliki 4 jenis obat yang disimpan menggunakan array, yaitu:

| No. | Nama Obat | Harga | Stok |
|---|---|---:|---:|
| 1 | Paracetamol | Rp5.000 | 100 |
| 2 | Amoxicillin | Rp12.000 | 50 |
| 3 | Vitamin C | Rp25.000 | 5 |
| 4 | Dexametason | Rp10.000 | 150 |

**Menghitung Total Pembayaran**
```java
public static int hitungTotal(int harga, int jumlah) {
    return harga * jumlah;
}
```
Method ini digunakan untuk menghitung total harga berdasarkan harga satuan obat dikalikan dengan jumlah obat yang dibeli.

**Menghitung Diskon**
```java
public static int hitungDiskon(int total, int jumlah) {
    if (jumlah >= 10) {
        return total * 10 / 100;
    }
    return 0;
}
```
Diskon sebesar 10% diberikan apabila jumlah obat yang dibeli mencapai minimal 10. Jika jumlah pembelian kurang dari 10, pengguna tidak mendapatkan diskon.

**Menambahkan Stok**
```java
public static void tambahStok(int[] stok, int no, int jumlah) {
    stok[no] = stok[no] + jumlah;
}
```
Method ini digunakan untuk menambahkan jumlah stok obat berdasarkan nomor obat yang dipilih oleh pengguna.

**Menghitung Total Nilai Stok**
```java
public static int hitungNilaiStok(int[] harga, int[] stok, int n) {
    if (n == 0) {
        return 0;
    }
    return harga[n - 1] * stok[n - 1] + hitungNilaiStok(harga, stok, n - 1);
}
```
Method ini digunakan untuk menghitung seluruh nilai stok obat dengan mengalikan harga setiap obat dengan jumlah stok yang tersedia. Proses perhitungan menggunakan konsep rekursi, yaitu method memanggil dirinya sendiri sampai seluruh data obat selesai dihitung.

## 4. Teknologi yang Digunakan
- Bahasa Pemrograman: Java
- Library: java.util.Scanner
- Tipe Data: String, int, dan boolean (melalui kondisi)
- Struktur Data: Array
- Input: Scanner
- Percabangan: if, else if, dan else
- Perulangan: for dan do-while
- Method: tampilMenu(), tampilObat(), hitungTotal(), hitungDiskon(), tambahStok(), jualObat(), dan hitungNilaiStok()
- Konsep Pemrograman: Function/Method, Parameter, Return Value, dan Rekursi
- Operator: Aritmatika dan perbandingan
- Output: System.out.println() dan System.out.print()

## 5. Cara Menjalankan Program
1. Pastikan Java Development Kit (JDK) sudah terinstal di komputer.
2. Buka file `Projek4pbo.java` menggunakan Visual Studio Code atau IDE Java lainnya.
3. Jalankan program melalui terminal atau fitur Run pada IDE.
4. Program akan menampilkan menu utama apotek.
5. Pilih menu 1 untuk melihat daftar obat beserta harga dan stok yang tersedia.
6. Pilih menu 2 untuk menambahkan stok obat dengan memasukkan nomor obat dan jumlah stok yang ingin ditambahkan.
7. Pilih menu 3 untuk melakukan transaksi penjualan dengan memasukkan nomor obat dan jumlah pembelian.
8. Pilih menu 4 untuk melihat total nilai seluruh stok obat yang tersedia.
9. Pilih menu 0 untuk keluar dari program.
10. Program akan terus menampilkan menu utama selama pengguna belum memilih menu keluar.

## 6. Contoh Output Program

**Menampilkan Daftar Obat**
```text
=== APOTEK ===
1. Lihat obat
2. Tambah stok
3. Jual obat
4. Total nilai stok
0. Keluar
Pilih: 1

1. Paracetamol | Rp5000 | stok 100
2. Amoxicillin | Rp12000 | stok 50
3. Vitamin C | Rp25000 | stok 5
4. Dexametason | Rp10000 | stok 150
```

**Melakukan Transaksi Penjualan**
```text
=== APOTEK ===
1. Lihat obat
2. Tambah stok
3. Jual obat
4. Total nilai stok
0. Keluar
Pilih: 3

Nomor obat (1-4): 1
Jumlah beli: 10
Total  : Rp50000
Diskon : Rp5000
Bayar  : Rp45000
```

**Menghitung Total Nilai Stok**
```text
=== APOTEK ===
1. Lihat obat
2. Tambah stok
3. Jual obat
4. Total nilai stok
0. Keluar
Pilih: 4

Total nilai stok: Rp4625000
```

## 7. Tujuan Program
Program ini dibuat untuk menerapkan konsep pemrograman Java dalam pembuatan aplikasi pengelolaan data dan transaksi sederhana. Materi yang diterapkan meliputi penggunaan variabel, tipe data, array, input menggunakan Scanner, struktur percabangan, perulangan, serta pembuatan method dengan parameter dan nilai kembalian. Selain itu, program ini juga menerapkan konsep rekursi untuk menghitung total nilai seluruh stok obat. Melalui program ini, pengguna dapat memahami bagaimana beberapa konsep pemrograman Java digunakan secara bersamaan untuk membuat aplikasi yang memiliki fungsi pengelolaan data, penambahan stok, transaksi penjualan, dan perhitungan nilai persediaan obat.

💡 Catatan: Seluruh perubahan stok dan transaksi hanya disimpan sementara selama program berjalan. Data akan kembali ke nilai awal ketika program dijalankan ulang karena belum menggunakan database atau penyimpanan permanen.
