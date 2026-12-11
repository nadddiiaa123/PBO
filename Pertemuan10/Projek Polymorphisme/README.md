# Program Apotek – Inheritance & Polymorphism Java

## 📌 Deskripsi Program
Program ini merupakan aplikasi sederhana untuk mengelola data obat di apotek menggunakan Java. Program menerapkan konsep **Inheritance (Pewarisan)**, **Method Overriding**, dan **Polymorphism** dengan contoh obat bebas, obat resep, dan antibiotik.

Selain itu, program memakai konsep dasar lain seperti array of object, method dengan parameter dan return value, percabangan, perulangan, rekursif, serta perbedaan pass by value dan pass by reference. Pengguna berinteraksi lewat menu di terminal.

## 🗂️ Daftar File

| File | Peran |
|------|-------|
| `Obat.java` | Super class |
| `ObatBebas.java` | Sub class dari `Obat` |
| `ObatResep.java` | Sub class dari `Obat` |
| `Antibiotik.java` | Sub class dari `ObatResep` |
| `main_apotek.java` | Class utama berisi menu dan method-method program |

## 🗂️ Struktur Class

```
Obat
├── ObatBebas
└── ObatResep
    └── Antibiotik
```

### 1. Obat.java (Super Class)
* Merupakan class induk yang memiliki atribut `private`:
  * `nama` (String)
  * `harga` (int)
  * `stok` (int)
* Memiliki constructor `Obat(String n, int h, int s)` untuk mengisi data awal.
* Memiliki getter: `getNama()`, `getHarga()`, `getStok()`.
* Memiliki setter: `setHarga()` dan `setStok()` untuk mengubah harga dan stok.
* Memiliki method `tampilInfo()` yang menampilkan nama, harga, dan stok. Method ini dibuat untuk di-override oleh class turunan (dasar polymorphism).

### 2. ObatBebas.java (Sub Class)
* Merupakan turunan dari class `Obat`.
* Memiliki atribut tambahan:
  * `kegunaan` (String), yaitu fungsi obat, misalnya "Demam".
* Memanggil constructor induk dengan `super(n, h, s)`.
* Memiliki method `getKegunaan()`.
* **Override** `tampilInfo()`: memanggil `super.tampilInfo()`, lalu menambahkan baris kegunaan.

### 3. ObatResep.java (Sub Class)
* Merupakan turunan kedua dari class `Obat`.
* Memiliki atribut tambahan:
  * `dosisMg` (int), yaitu dosis obat dalam miligram.
* Memiliki method `getDosisMg()`.
* **Override** `tampilInfo()`: memanggil `super.tampilInfo()`, lalu menambahkan baris dosis.

### 4. Antibiotik.java (Sub Class)
* Merupakan turunan dari class `ObatResep`.
* Mewarisi atribut dan method dari `ObatResep` serta `Obat`.
* Memiliki atribut tambahan:
  * `lamaHari` (int), yaitu lama konsumsi obat dalam hari.
* Memiliki method `getLamaHari()`.
* **Override** `tampilInfo()`: memanggil `super.tampilInfo()` (yang sudah menampilkan nama, harga, stok, dan dosis), lalu menambahkan baris lama konsumsi.

### 5. main_apotek.java (Class Utama)
Berisi data obat awal dalam array dan menu program.

**Data awal (array `Obat`):**

| No | Nama | Harga | Stok |
|----|------|-------|------|
| 1 | Paracetamol | Rp5.000 | 100 |
| 2 | Amoxicillin | Rp12.000 | 50 |
| 3 | Vitamin C | Rp25.000 | 5 |
| 4 | Dexametason | Rp10.000 | 150 |

**Method yang tersedia:**
* `tampilMenu()` menampilkan pilihan menu.
* `tampilObat()` menampilkan semua obat (nama, harga, stok).
* `hitungTotal()` menghitung harga dikali jumlah beli.
* `hitungDiskon()` memberi diskon 10% jika membeli minimal 10 buah.
* `tambahStok()` menambah stok obat.
* `jualObat()` memvalidasi jumlah beli, mengurangi stok, lalu menampilkan total, diskon, dan jumlah bayar.
* `naikHargaValue()` dan `naikHargaReference()` untuk demo perbedaan value dan reference.
* `hitungNilaiStok()` menghitung total nilai stok secara rekursif.
* `tampilInheritance()` menampilkan objek `ObatBebas`, `ObatResep`, dan `Antibiotik` lewat getter masing-masing.
* `tampilPolymorphism()` menyimpan keempat jenis obat dalam satu array bertipe `Obat`, lalu memanggil `tampilInfo()` pada setiap elemen.

**Menu program:**

| Pilihan | Fungsi |
|---------|--------|
| 1 | Lihat obat |
| 2 | Tambah stok |
| 3 | Jual obat |
| 4 | Total nilai stok |
| 5 | Demo value & reference |
| 6 | Demo inheritance |
| 7 | Demo polymorphism |
| 0 | Keluar |

## ⚙️ Konsep yang Digunakan

* **Hierarchical Inheritance**: `ObatBebas` dan `ObatResep` sama-sama mewarisi `Obat`.
* **Multilevel Inheritance**: `Antibiotik` mewarisi `ObatResep`, sedangkan `ObatResep` mewarisi `Obat`.
* **Method Overriding**: `tampilInfo()` ditimpa di `ObatBebas`, `ObatResep`, dan `Antibiotik`, dengan `super.tampilInfo()` untuk memakai tampilan induknya.
* **Polymorphism**: array bertipe `Obat` berisi objek dari class yang berbeda, dan pemanggilan `tampilInfo()` yang sama menghasilkan tampilan berbeda sesuai jenis objeknya.
* **Encapsulation**: atribut dibuat `private` dan diakses lewat getter dan setter.
* **Pass by value vs pass by reference**: `int` yang dikirim ke method tidak berubah, sedangkan objek yang dikirim ikut berubah.
* **Rekursif**: dipakai untuk menjumlahkan nilai seluruh stok.

## 💻 Output Program

Contoh output pada menu 7 (Demo polymorphism):

```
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

Contoh output pada menu 5 (Demo value & reference), dengan harga awal Rp5.000:

```
Value: Rp5000 (tidak berubah)
Reference: Rp6000 (berubah)
```

## ▶️ Cara Menjalankan

```bash
javac *.java
java main_apotek
```

## 🎯 Tujuan Pembelajaran
Memahami konsep Inheritance dan Polymorphism dalam Java melalui hubungan class induk dan class turunan. Class turunan dapat memakai atribut dan method dari class di atasnya, dan dengan overriding, satu pemanggilan method pada array bertipe class induk dapat menghasilkan tampilan yang berbeda sesuai jenis objeknya. Program ini juga melatih penggunaan array, method, rekursif, serta perbedaan value dan reference dalam satu aplikasi sederhana.
