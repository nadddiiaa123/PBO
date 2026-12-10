# 💊 PROGRAM SISTEM PENGELOLAAN APOTEK BERBASIS OOP

## 1. Deskripsi Program
Program ini merupakan aplikasi sederhana berbasis Java yang digunakan untuk mengelola data obat pada sebuah apotek dengan menerapkan konsep Object-Oriented Programming (OOP). Program menyediakan beberapa fitur, yaitu melihat daftar obat, menambahkan stok, melakukan transaksi penjualan, menghitung total nilai stok, serta melakukan demonstrasi perbedaan value dan reference parameter. Data setiap obat disimpan menggunakan objek dari class Obat yang memiliki atribut nama, harga, dan stok. Atribut tersebut menggunakan access modifier private sehingga tidak dapat diakses secara langsung dari luar class. Untuk membaca dan mengubah data, program menggunakan method getter dan setter. Selain itu, program juga menerapkan konsep rekursi untuk menghitung total nilai seluruh stok obat.

## 2. Fitur Program
Program ini memiliki beberapa fitur utama, yaitu:
- Menampilkan daftar obat beserta nama, harga, dan jumlah stok yang tersedia.
- Menambahkan jumlah stok obat melalui method setter.
- Melakukan transaksi penjualan obat berdasarkan jumlah pembelian.
- Menghitung total harga berdasarkan harga satuan dan jumlah obat.
- Memberikan diskon sebesar 10% apabila pembelian mencapai minimal 10 obat.
- Mengurangi stok secara otomatis setelah transaksi penjualan berhasil.
- Melakukan validasi terhadap nomor obat dan jumlah pembelian.
- Menghitung total nilai seluruh stok obat menggunakan konsep rekursi.
- Menampilkan demonstrasi perbedaan value parameter dan reference parameter.
- Menerapkan konsep encapsulation menggunakan atribut private, getter, dan setter.

## 3. Konsep dan Perhitungan yang Digunakan

**Class dan Object**

```java
class Obat {
    private String nama;
    private int harga, stok;
}
```

Class Obat digunakan sebagai tempat untuk menyimpan data setiap obat. Program kemudian membuat beberapa objek dari class tersebut untuk menyimpan informasi Paracetamol, Amoxicillin, Vitamin C, dan Dexametason.

**Encapsulation, Getter, dan Setter**

```java
public String getNama() { return nama; }
public int getHarga() { return harga; }
public int getStok() { return stok; }

public void setHarga(int h) { harga = h; }
public void setStok(int s) { stok = s; }
```

Konsep encapsulation diterapkan dengan menggunakan access modifier private pada atribut nama, harga, dan stok. Dengan demikian, data tidak dapat diakses atau diubah secara langsung dari luar class Obat. Method getter digunakan untuk mengambil nilai atribut, sedangkan setter digunakan untuk mengubah nilai atribut tersebut.

**Menghitung Total Pembayaran**

```java
public static int hitungTotal(int harga, int jumlah) {
    return harga * jumlah;
}
```

Method ini digunakan untuk menghitung total harga obat berdasarkan harga satuan dikalikan dengan jumlah pembelian.

**Menghitung Diskon**

```java
public static int hitungDiskon(int total, int jumlah) {
    return (jumlah >= 10) ? total * 10 / 100 : 0;
}
```

Program memberikan diskon sebesar 10% apabila jumlah pembelian minimal 10 obat. Perhitungan tersebut menggunakan operator ternary untuk menentukan apakah pembeli mendapatkan diskon atau tidak.

**Menambahkan Stok Obat**

```java
public static void tambahStok(Obat o, int jumlah) {
    o.setStok(o.getStok() + jumlah);
}
```

Method ini digunakan untuk menambahkan jumlah stok obat. Nilai stok sebelumnya diambil menggunakan getter, kemudian ditambahkan dengan jumlah stok baru dan disimpan kembali menggunakan setter.

**Value dan Reference Parameter**

```java
public static void naikHargaValue(int x) {
    x = x + 1000;
}

public static void naikHargaReference(Obat o) {
    o.setHarga(o.getHarga() + 1000);
}
```

Bagian ini digunakan untuk menunjukkan perbedaan antara pengiriman nilai primitif dan pengiriman referensi objek. Pada value parameter, perubahan hanya terjadi pada salinan nilai sehingga harga asli tidak berubah. Sementara itu, pada reference parameter, method menerima referensi objek Obat sehingga perubahan atribut harga akan memengaruhi objek aslinya.

**Menghitung Total Nilai Stok dengan Rekursi**

```java
public static int hitungNilaiStok(Obat[] d, int n) {
    if (n == 0) return 0;
    return d[n - 1].getHarga() * d[n - 1].getStok()
           + hitungNilaiStok(d, n - 1);
}
```

Method ini digunakan untuk menghitung total nilai seluruh stok obat dengan mengalikan harga setiap obat dengan jumlah stoknya. Perhitungan menggunakan konsep rekursi, yaitu method memanggil dirinya sendiri sampai seluruh data obat selesai dihitung. Kondisi `n == 0` digunakan sebagai kondisi berhenti agar proses rekursi tidak berjalan terus-menerus.

## 4. Teknologi yang Digunakan
- Bahasa Pemrograman: Java
- Library: java.util.Scanner
- Tipe Data: String dan int
- Struktur Data: Array of Objects
- Input: Scanner
- Percabangan: if, else if, dan else
- Perulangan: for dan do-while
- Class: Obat dan Projek5pbo
- Method: tampilMenu(), tampilObat(), hitungTotal(), hitungDiskon(), tambahStok(), jualObat(), naikHargaValue(), naikHargaReference(), dan hitungNilaiStok()
- Konsep OOP: Class, Object, Encapsulation, Getter, dan Setter
- Konsep Parameter: Value dan Reference Parameter
- Konsep Rekursi: Method memanggil dirinya sendiri
- Operator: Aritmatika, perbandingan, dan ternary
- Output: System.out.println() dan System.out.print()

## 5. Cara Menjalankan Program
1. Pastikan Java Development Kit (JDK) sudah terinstal di komputer.
2. Buka file `Projek5pbo.java` menggunakan Visual Studio Code atau IDE Java lainnya.
3. Jalankan program melalui terminal atau fitur Run pada IDE.
4. Program akan menampilkan menu utama apotek.
5. Pilih menu 1 untuk melihat daftar obat beserta harga dan stok yang tersedia.
6. Pilih menu 2 untuk menambahkan stok obat dengan memasukkan nomor obat dan jumlah stok yang ingin ditambahkan.
7. Pilih menu 3 untuk melakukan transaksi penjualan dengan memasukkan nomor obat dan jumlah pembelian.
8. Pilih menu 4 untuk menghitung total nilai seluruh stok obat yang tersedia.
9. Pilih menu 5 untuk melihat demonstrasi perbedaan value dan reference parameter dengan memasukkan nomor obat.
10. Pilih menu 0 untuk keluar dari program.
11. Program akan terus menampilkan menu utama selama pengguna belum memilih menu keluar.

## 6. Contoh Output Program

**Menampilkan Daftar Obat**

```text
=== APOTEK ===
1. Lihat obat
2. Tambah stok
3. Jual obat
4. Total nilai stok
5. Demo value & reference
0. Keluar
Pilih: 1

1. Paracetamol | Rp5000 | stok 100
2. Amoxicillin | Rp12000 | stok 50
3. Vitamin C | Rp25000 | stok 5
4. Dexametason | Rp10000 | stok 150
```

**Melakukan Transaksi Penjualan**

```text
Pilih: 3
Nomor obat (1-4): 1
Jumlah beli: 10

Total: Rp50000 | Diskon: Rp5000 | Bayar: Rp45000
```

**Demonstrasi Value dan Reference Parameter**

```text
Pilih: 5
Nomor obat (1-4): 1

Value: Rp5000 (tidak berubah)
Reference: Rp6000 (berubah)
```

**Menghitung Total Nilai Stok**

```text
Pilih: 4

Total nilai stok: Rp4625000
```

## 7. Tujuan Program
Program ini dibuat untuk menerapkan konsep Object-Oriented Programming (OOP) dalam bahasa pemrograman Java melalui pembuatan aplikasi pengelolaan data obat sederhana. Materi yang diterapkan meliputi penggunaan class dan object, encapsulation, access modifier private, getter dan setter, serta penggunaan array of objects untuk menyimpan beberapa data obat. Selain itu, program ini juga menerapkan penggunaan method dengan parameter dan nilai kembalian, percabangan, perulangan, serta konsep rekursi dalam proses perhitungan total nilai stok. Melalui fitur demonstrasi value dan reference parameter, pengguna juga dapat memahami perbedaan perubahan nilai pada tipe data primitif dengan perubahan atribut pada sebuah objek. Dengan adanya program ini, pengguna dapat memahami bagaimana berbagai konsep OOP digunakan untuk membangun aplikasi yang memiliki fungsi pengelolaan data dan transaksi.

💡 Catatan:
- Diskon 10% diberikan berdasarkan jumlah obat yang dibeli, bukan berdasarkan nominal total pembayaran.
- Setiap penggunaan menu demo value dan reference akan menaikkan harga asli obat sebesar Rp1.000 melalui reference parameter.
- Perubahan data obat hanya tersimpan selama program berjalan dan belum menggunakan database atau penyimpanan permanen.
