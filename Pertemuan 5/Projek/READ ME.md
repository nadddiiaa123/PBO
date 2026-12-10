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

Konsep encapsulation diterapkan dengan menggunakan access modifier private pada atribut nama, harga, dan stok. Dengan demikian, data tidak dapat
