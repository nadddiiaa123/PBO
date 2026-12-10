# 🛒 PROGRAM PEMBERIAN DISKON MINIMUM PEMBELIAN

## 1. Deskripsi Program
Program ini merupakan aplikasi sederhana berbasis Java yang digunakan untuk menghitung potongan harga berdasarkan jumlah total pembelian. Pengguna diminta untuk memasukkan nominal pembelian, kemudian program akan menentukan persentase diskon sesuai dengan batas minimum pembelian yang telah ditentukan. Terdapat tiga tingkatan diskon, yaitu 5%, 10%, dan 20%. Apabila jumlah pembelian belum mencapai batas minimum yang ditentukan, pengguna tidak mendapatkan diskon. Setelah persentase diskon ditentukan, program akan menghitung jumlah potongan harga dan total pembayaran yang harus dibayarkan oleh pengguna.

## 2. Fitur Program
Program ini memiliki beberapa fitur utama, yaitu:
- Menerima input total pembelian dari pengguna.
- Menentukan persentase diskon berdasarkan nominal pembelian.
- Memberikan diskon sebesar 5% untuk pembelian minimal Rp100.000.
- Memberikan diskon sebesar 10% untuk pembelian minimal Rp250.000.
- Memberikan diskon sebesar 20% untuk pembelian minimal Rp500.000.
- Menghitung jumlah potongan harga secara otomatis.
- Menghitung total pembayaran setelah dikurangi diskon.
- Menampilkan rincian pembelian, persentase diskon, potongan harga, dan total pembayaran.

## 3. Rumus dan Logika yang Digunakan

**Penentuan Persentase Diskon**
```java
if(pembelian >= 500000){
    diskon = 20;
}
else if (pembelian >= 250000){
    diskon = 10;
}
else if (pembelian >= 100000){
    diskon = 5;
}
else {
    diskon = 0;
}
```

Program menggunakan percabangan if-else untuk menentukan diskon berdasarkan jumlah pembelian.

**Ketentuan Diskon**

| Total Pembelian | Diskon |
|---|---|
| ≥ Rp500.000 | 20% |
| ≥ Rp250.000 | 10% |
| ≥ Rp100.000 | 5% |
| < Rp100.000 | 0% |

**Menghitung Potongan Harga**
```java
potongan = pembelian * diskon / 100;
```
Rumus ini digunakan untuk mengetahui jumlah uang yang dipotong berdasarkan persentase diskon yang diperoleh.

**Menghitung Total Pembayaran**
```java
totalBayar = pembelian - potongan;
```
Total pembayaran diperoleh dari jumlah pembelian awal dikurangi potongan harga.

## 4. Teknologi yang Digunakan
- Bahasa Pemrograman: Java
- Library: java.util.Scanner
- Tipe Data: double
- Input: Scanner
- Percabangan: if, else if, dan else
- Operator: Perbandingan (>=) dan aritmatika (+, -, *, /)
- Output: System.out.println() dan System.out.print()

## 5. Cara Menjalankan Program
1. Pastikan Java Development Kit (JDK) sudah terinstal di komputer.
2. Buka file `pertemuan3pbo_DiskonMinimumPembelian.java` menggunakan Visual Studio Code atau IDE Java lainnya.
3. Jalankan program melalui terminal atau fitur Run pada IDE.
4. Masukkan nominal total pembelian sesuai permintaan program.
5. Program akan memeriksa nominal pembelian berdasarkan ketentuan diskon.
6. Setelah persentase diskon ditentukan, program akan menghitung potongan harga.
7. Program akan menampilkan jumlah pembelian, persentase diskon, potongan harga, dan total pembayaran.

## 6. Contoh Output Program

```text
Pemberian Diskon dengan jumlah pembelian tertentu
Masukkan total pembelian :500000
Jumlah pembelian : Rp 500000.0
Diskon           : 20.0 %
Potongan harga   : Rp 100000.0
Total bayar      : Rp 400000.0
```

Contoh lainnya:

```text
Pemberian Diskon dengan jumlah pembelian tertentu
Masukkan total pembelian :200000
Jumlah pembelian : Rp 200000.0
Diskon           : 5.0 %
Potongan harga   : Rp 10000.0
Total bayar      : Rp 190000.0
```

## 7. Tujuan Program
Program ini dibuat untuk menerapkan konsep dasar pemrograman Java dalam proses perhitungan transaksi pembelian. Materi yang diterapkan meliputi penggunaan variabel, tipe data double, input menggunakan Scanner, struktur percabangan if-else bertingkat, serta operasi aritmatika. Selain itu, program ini juga membantu pengguna memahami bagaimana suatu kondisi digunakan untuk menentukan persentase diskon dan bagaimana hasil perhitungan tersebut digunakan untuk memperoleh total pembayaran akhir.

💡 Catatan: Program menggunakan kondisi pembelian minimal sehingga nominal yang tepat mencapai batas Rp100.000, Rp250.000, atau Rp500.000 sudah berhak mendapatkan diskon sesuai tingkatannya.
