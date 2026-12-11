# Pertemuan 10 – Inheritance, Polymorphism & Hak Akses Java

## 📌 Deskripsi Program
Program ini merupakan penerapan konsep **Inheritance (Pewarisan)**, **Method Overriding**, **Polymorphism**, dan **Access Modifier** (hak akses) dalam Java dengan contoh data hewan berdasarkan jenis makanannya.

Pengguna memasukkan sejumlah hewan (Herbivora, Karnivora, Omnivora, atau Insektivora). Semua hewan disimpan dalam satu array bertipe `Animal`, lalu ditampilkan datanya. Walaupun dipanggil dengan cara yang sama, hasil setiap hewan berbeda sesuai jenis objeknya.

## 🗂️ Daftar File

Semua file berada dalam package `Pertemuan10`.

| File | Peran |
|------|-------|
| `Animal.java` | Super class |
| `Herbivora.java` | Sub class dari `Animal` |
| `Karnivora.java` | Sub class dari `Animal` |
| `Omnivora.java` | Sub class dari `Animal` |
| `Insektivora.java` | Sub class dari `Animal` |
| `Main.java` | Class utama (input, penyimpanan array, dan output) |

## 🗂️ Struktur Class

```
Animal
├── Herbivora
├── Karnivora
├── Omnivora
└── Insektivora
```

### 1. Animal.java (Super Class)
* Merupakan class induk yang memiliki atribut dengan hak akses berbeda:
  * `nama` (**public**): bisa diakses dari mana saja.
  * `umur` (**private**): hanya bisa diakses lewat getter dan setter.
  * `makanan` (**protected**): bisa diakses class turunan dan class satu package.
* Constructor `Animal(nama, umur, makanan)` mengisi data awal, dan umur diisi lewat `setUmur()` agar langsung dicek.
* `getUmur()` dan `setUmur()`: setter hanya menerima umur yang tidak negatif. Jika negatif, muncul pesan "Umur tidak boleh negatif!" dan umur lama tetap dipakai.
* `makan()` dan `bersuara()`: versi umum yang nanti di-override oleh class turunan.
* `tampilkanInfo()`: menampilkan nama, umur, makanan, ciri, dan napas.
* `tampilkanCiri()` (**protected**): bisa di-override oleh class turunan.
* `bernapas()` (**private**): hanya bisa dipanggil dari dalam `Animal`, tetapi tetap ikut tampil lewat `tampilkanInfo()`.

### 2. Herbivora.java (Sub Class)
* Merupakan turunan dari `Animal`, makanan otomatis diisi **Tumbuhan** lewat `super`.
* Atribut tambahan: `habitat` (public), `jumlahLambung` (private), `jenisGigi` (protected, otomatis "Gigi seri dan geraham lebar").
* Meng-override `makan()`, `bersuara()` ("Mooo"), `tampilkanInfo()`, dan `tampilkanCiri()`.
* Memiliki method private `infoLambung()` untuk menampilkan jumlah ruang lambung.

### 3. Karnivora.java (Sub Class)
* Merupakan turunan dari `Animal`, makanan otomatis diisi **Daging**.
* Atribut tambahan: `habitat` (public), `kecepatanLari` (private), `jenisGigi` (protected, otomatis "Gigi taring tajam").
* Meng-override `makan()`, `bersuara()` ("Roaarr!"), `tampilkanInfo()`, dan `tampilkanCiri()`.
* Memiliki method private `berburu()` untuk menampilkan kecepatan lari.

### 4. Omnivora.java (Sub Class)
* Merupakan turunan dari `Animal`, makanan otomatis diisi **Tumbuhan dan daging**.
* Atribut tambahan: `habitat` (public), `makananFavorit` (private), `jenisGigi` (protected, otomatis "Gigi taring dan geraham").
* Meng-override `makan()`, `bersuara()` ("Grrr!"), `tampilkanInfo()`, dan `tampilkanCiri()`.
* Memiliki method private `infoFavorit()` untuk menampilkan makanan favorit.

### 5. Insektivora.java (Sub Class)
* Merupakan turunan dari `Animal`, makanan otomatis diisi **Serangga**.
* Atribut tambahan: `habitat` (public), `panjangLidah` (private), `alatMakan` (protected, otomatis "Lidah panjang dan lengket").
* Meng-override `makan()`, `bersuara()` ("Sss... sss..."), `tampilkanInfo()`, dan `tampilkanCiri()`.
* Ciri yang tampil adalah alat makan (lidah), bukan gigi.
* Memiliki method private `infoLidah()` untuk menampilkan panjang lidah.

### 6. Main.java (Class Utama)
* Menanyakan jumlah hewan yang ingin dimasukkan.
* Untuk setiap hewan, pengguna memilih jenis (1-4), lalu mengisi nama, umur, habitat, dan satu data khusus sesuai jenisnya (jumlah lambung, kecepatan lari, makanan favorit, atau panjang lidah).
* Semua objek disimpan dalam satu array `Animal[] daftarHewan`.
* Menampilkan data semua hewan dengan memanggil `tampilkanInfo()`, `makan()`, dan `bersuara()`.
* Bagian **Contoh Hak Akses** menunjukkan:
  * `nama` (public) dan `makanan` (protected) bisa diakses langsung karena `Main` satu package dengan `Animal`.
  * `umur` (private) hanya bisa diubah dan dibaca lewat `setUmur()` dan `getUmur()`.

## ⚙️ Konsep yang Digunakan

* **Hierarchical Inheritance**: `Herbivora`, `Karnivora`, `Omnivora`, dan `Insektivora` sama-sama mewarisi `Animal`.
* **Method Overriding**: `makan()`, `bersuara()`, `tampilkanInfo()`, dan `tampilkanCiri()` ditimpa di setiap class turunan.
* **Polymorphism**: array bertipe `Animal` menyimpan berbagai jenis hewan, dan method yang berjalan menyesuaikan objek aslinya.
* **Penggunaan `super`**: untuk memanggil constructor dan `tampilkanInfo()` milik class induk.
* **Encapsulation**: `umur` dibuat private dan divalidasi lewat setter.
* **Access Modifier**: `public`, `protected`, dan `private` dipakai pada atribut maupun method.

## 💻 Output Program

Contoh output untuk satu objek `Herbivora` (nama Sapi, umur 5, habitat Padang rumput, 4 ruang lambung):

```
Kategori : Herbivora
Nama     : Sapi
Umur     : 5 tahun
Makanan  : Tumbuhan
Ciri     : Gigi seri dan geraham lebar
Napas    : Sapi sedang bernapas.
Habitat  : Padang rumput
Lambung  : 4 ruang
Sapi sedang mengunyah rumput.
Sapi bersuara: Mooo
```

Jika umur baru yang dimasukkan di bagian hak akses bernilai negatif, muncul pesan "Umur tidak boleh negatif!" dan umur lama tetap dipakai.

## ▶️ Cara Menjalankan

Karena memakai package `Pertemuan10`, jalankan dari folder di atas folder `Pertemuan10`:

```bash
javac Pertemuan10/*.java
java Pertemuan10.Main
```

## 🎯 Tujuan Pembelajaran
Memahami cara kerja inheritance, overriding, dan polymorphism dalam Java, serta perbedaan hak akses `public`, `protected`, dan `private`. Program ini menunjukkan bahwa satu array bertipe class induk dapat menyimpan berbagai objek turunan, dan setiap objek menjalankan versi method-nya sendiri.
