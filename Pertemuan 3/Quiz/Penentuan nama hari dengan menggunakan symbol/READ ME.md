# 📅 PROGRAM PENENTUAN NAMA HARI

## 1. Deskripsi Program
Program ini merupakan aplikasi sederhana berbasis Java yang digunakan untuk menentukan nama hari berdasarkan kode angka yang dimasukkan oleh pengguna. Program menerima input berupa bilangan bulat dari 0 sampai 6. Setiap angka memiliki arti yang mewakili nama hari dalam satu minggu, dimulai dari hari Minggu hingga Sabtu. Setelah pengguna memasukkan kode hari, program akan melakukan pemeriksaan menggunakan struktur percabangan if-else untuk menampilkan nama hari yang sesuai. Apabila kode yang dimasukkan berada di luar rentang 0 sampai 6, program akan menampilkan pesan bahwa kode hari tidak valid.

## 2. Fitur Program
Program ini memiliki beberapa fitur utama, yaitu:
- Menerima input kode hari berupa angka dari pengguna.
- Mengubah kode angka menjadi nama hari.
- Menampilkan nama hari berdasarkan kode yang dimasukkan.
- Menggunakan percabangan if-else untuk memeriksa setiap kode hari.
- Melakukan validasi apabila pengguna memasukkan angka di luar rentang 0 sampai 6.
- Menampilkan pesan apabila kode hari tidak sesuai.

## 3. Logika yang Digunakan

**Penentuan Nama Hari**
```java
if(kode == 0){
    System.out.println("Kode " + kode + " adalah hari MINGGU");
}
else if(kode == 1){
    System.out.println("Kode " + kode + " adalah hari SENIN");
}
else if(kode == 2){
    System.out.println("Kode " + kode + " adalah hari SELASA");
}
```

Program menggunakan percabangan if-else untuk mencocokkan angka yang dimasukkan dengan kode hari yang sudah ditentukan.

**Daftar Kode Hari**

| Kode | Nama Hari |
|---|---|
| 0 | Minggu |
| 1 | Senin |
| 2 | Selasa |
| 3 | Rabu |
| 4 | Kamis |
| 5 | Jumat |
| 6 | Sabtu |

**Validasi Kode Hari**
```java
else{
    System.out.println("Kode hari tidak valid");
}
```
Kondisi ini dijalankan apabila pengguna memasukkan angka selain 0 sampai 6.

## 4. Teknologi yang Digunakan
- Bahasa Pemrograman: Java
- Library: java.util.Scanner
- Tipe Data: int
- Input: Scanner
- Percabangan: if, else if, dan else
- Operator: Perbandingan (==)
- Output: System.out.println() dan System.out.print()

## 5. Cara Menjalankan Program
1. Pastikan Java Development Kit (JDK) sudah terinstal di komputer.
2. Buka file `pertemuan3pbo_PenentuanNamaHariDenganMemberikanSymbo.java` menggunakan Visual Studio Code atau IDE Java lainnya.
3. Jalankan program melalui terminal atau fitur Run pada IDE.
4. Masukkan kode hari berupa angka 0 sampai 6.
5. Program akan memeriksa angka yang dimasukkan dan mencocokkannya dengan kondisi yang tersedia.
6. Nama hari yang sesuai akan ditampilkan pada layar.
7. Jika angka yang dimasukkan berada di luar rentang tersebut, program akan menampilkan pesan kode hari tidak valid.

## 6. Contoh Output Program

```text
Masukkan kode hari (0-6):3
Kode 3 adalah hari RABU
```

Contoh lainnya:

```text
Masukkan kode hari (0-6):6
Kode 6 adalah hari SABTU
```

Contoh input tidak valid:

```text
Masukkan kode hari (0-6):8
Kode hari tidak valid
```

## 7. Tujuan Program
Program ini dibuat untuk memahami penggunaan struktur percabangan dalam bahasa pemrograman Java, khususnya if-else bertingkat. Selain itu, program ini juga menerapkan penggunaan variabel, tipe data integer, input menggunakan Scanner, serta operator perbandingan untuk memeriksa kesesuaian suatu nilai dengan kondisi yang telah ditentukan. Melalui program ini, pengguna dapat memahami bagaimana sebuah program memilih keluaran berdasarkan beberapa kemungkinan kondisi yang berbeda.

💡 Catatan: Program menggunakan angka 0 sebagai kode hari Minggu dan angka 6 sebagai kode hari Sabtu.
