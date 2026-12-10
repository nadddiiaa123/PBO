# 🔢 PROGRAM MENENTUKAN BILANGAN GANJIL ATAU GENAP

## 1. Deskripsi Program
Program ini merupakan aplikasi sederhana berbasis Java yang digunakan untuk menentukan apakah suatu bilangan termasuk bilangan ganjil atau genap. Pengguna diminta untuk memasukkan sebuah bilangan bulat melalui keyboard. Setelah bilangan dimasukkan, program akan melakukan pemeriksaan menggunakan operasi modulus (%) untuk mengetahui sisa hasil pembagian bilangan tersebut dengan angka 2. Berdasarkan hasil pemeriksaan tersebut, program akan menampilkan keterangan apakah bilangan yang dimasukkan termasuk bilangan ganjil, genap, atau nol.

## 2. Fitur Program
Program ini memiliki beberapa fitur utama, yaitu:
- Menerima input bilangan bulat dari pengguna.
- Memeriksa bilangan menggunakan operasi modulus (%).
- Menentukan apakah bilangan termasuk ganjil atau genap.
- Menampilkan hasil pemeriksaan berdasarkan bilangan yang dimasukkan.
- Menggunakan percabangan if-else untuk menentukan hasil kondisi.

## 3. Logika yang Digunakan

**Pemeriksaan Bilangan Genap**
```java
if(bilangan % 2 == 0){
    System.out.println(bilangan +" adalah genap");
}
```
Bilangan akan dinyatakan genap apabila hasil pembagian dengan 2 memiliki sisa 0.

**Pemeriksaan Bilangan Nol**
```java
else if(bilangan == 0){
    System.out.println(bilangan+ " bilangan adalah nol");
}
```
Kondisi ini digunakan untuk memeriksa apakah bilangan yang dimasukkan bernilai 0.

**Pemeriksaan Bilangan Ganjil**
```java
else{
    System.out.println(bilangan +" adalah ganjil");
}
```
Apabila bilangan tidak memenuhi kondisi sebelumnya, program akan menampilkan keterangan bahwa bilangan tersebut termasuk ganjil.

## 4. Teknologi yang Digunakan
- Bahasa Pemrograman: Java
- Library: java.util.Scanner
- Tipe Data: int
- Input: Scanner
- Percabangan: if, else if, dan else
- Operator: Modulus (%)
- Output: System.out.println() dan System.out.print()

## 5. Cara Menjalankan Program
1. Pastikan Java Development Kit (JDK) sudah terinstal di komputer.
2. Buka file `pertemuan3pbo_MenentukanBilanganGanjilAtauGenap.java` menggunakan Visual Studio Code atau IDE Java lainnya.
3. Jalankan program melalui terminal atau fitur Run pada IDE.
4. Masukkan sebuah bilangan bulat sesuai permintaan program.
5. Program akan memeriksa bilangan menggunakan operasi modulus.
6. Hasil pemeriksaan akan ditampilkan berupa keterangan bilangan ganjil atau genap.

## 6. Contoh Output Program

```text
Menentukan Bilangan ganjil atau genap
Masukkan bilangan: 7
7 adalah ganjil
```

Contoh lainnya:

```text
Menentukan Bilangan ganjil atau genap
Masukkan bilangan: 8
8 adalah genap
```

## 7. Tujuan Program
Program ini dibuat untuk memahami penerapan dasar pemrograman Java, khususnya penggunaan variabel, tipe data integer, input menggunakan Scanner, operator modulus, serta struktur percabangan if-else. Melalui program ini, pengguna dapat mempelajari bagaimana suatu kondisi diperiksa berdasarkan hasil operasi matematika dan bagaimana program menentukan keluaran yang sesuai dengan nilai yang dimasukkan.

💡 Catatan: Pada codingan saat ini, kondisi bilangan genap diperiksa terlebih dahulu sehingga input 0 akan menghasilkan keterangan bilangan genap. Kondisi else if untuk bilangan nol tidak akan dijalankan karena 0 sudah memenuhi kondisi pertama.
