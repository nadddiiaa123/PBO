# Program Apotek – Inheritance Java

## 📌 Deskripsi Program
Program ini merupakan aplikasi sederhana untuk mengelola data obat di apotek menggunakan Java. Program menerapkan konsep **Inheritance (Pewarisan)** dengan contoh obat bebas, obat resep, dan antibiotik.

Selain inheritance, program ini juga memakai konsep dasar lain seperti array of object, method dengan parameter dan return value, percabangan, perulangan, rekursif, serta perbedaan pass by value dan pass by reference. Pengguna berinteraksi lewat menu di terminal.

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

### 2. ObatBebas.java (Sub Class)
* Merupakan turunan dari class `Obat`.
* Memiliki atribut tambahan:
  * `kegunaan` (String), yaitu fungsi obat, misalnya "Demam".
* Memanggil constructor induk dengan `super(n, h, s)`.
* Memiliki method `getKegunaan()` untuk mengambil data kegunaan.

### 3. ObatResep.java (Sub Class)
* Merupakan turunan kedua dari class `Obat`.
* Memiliki atribut tambahan:
  * `dosisMg` (int), yaitu dosis obat dalam miligram.
* Memiliki method `getDosisMg()` untuk mengambil data dosis.

### 4. Antibiotik.java (Sub Class)
* Merupakan turunan dari class `ObatResep`.
* Mewarisi atribut dan method dari `ObatResep` serta `Obat`.
* Memiliki atribut tambahan:
  * `lamaHari` (int), yaitu lama konsumsi obat dalam hari.
* Memiliki method `getLamaHari()` untuk mengambil data lama konsumsi.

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
* `tampilInheritance()` menampilkan contoh objek `ObatBebas`, `ObatResep`, dan `Antibiotik`.

**Menu program:**

| Pilihan | Fungsi |
|---------|--------|
| 1 | Lihat obat |
| 2 | Tambah stok |
| 3 | Jual obat |
| 4 | Total nilai stok |
| 5 | Demo value & reference |
| 6 | Demo inheritance |
| 0 | Keluar |

## ⚙️ Konsep yang Digunakan

* **Hierarchical Inheritance**: `ObatBebas` dan `ObatResep` sama-sama mewarisi `Obat`.
* **Multilevel Inheritance**: `Antibiotik` mewarisi `ObatResep`, sedangkan `ObatResep` mewarisi `Obat`.
* **Encapsulation**: atribut dibuat `private` dan diakses lewat getter dan setter.
* **Pass by value vs pass by reference**: `int` yang dikirim ke method tidak berubah, sedangkan objek yang dikirim ikut berubah.
* **Rekursif**: dipakai untuk menjumlahkan nilai seluruh stok.

## 💻 Output Program

Contoh output pada menu 6 (Demo inheritance):

```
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
Memahami konsep Inheritance dalam Java melalui hubungan class induk dan class turunan, sehingga class turunan dapat memakai atribut dan method dari class di atasnya tanpa menulis ulang kode. Program ini juga melatih penggunaan array, method, rekursif, serta perbedaan value dan reference dalam satu aplikasi sederhana.
