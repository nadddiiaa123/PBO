# 📚 Program Data Buku

## 1. Deskripsi Program
Program Data Buku merupakan program sederhana berbasis Java yang digunakan untuk menampilkan informasi buku. Program ini menggunakan class `soalbuku` untuk menyimpan data berupa judul buku, nama penulis, dan tahun terbit.

Program menerapkan konsep Object-Oriented Programming (OOP), khususnya class, object, constructor, dan method. Data buku dimasukkan melalui constructor ketika objek dibuat, kemudian ditampilkan menggunakan method `tampilkanInfo()`.

## 2. Fitur Program
1. **Membuat Data Buku**  
   Menyimpan informasi buku berupa judul, nama penulis, dan tahun terbit.

2. **Membuat Objek Buku**  
   Membuat dua objek buku, yaitu `buku1` dan `buku2`, dengan informasi yang berbeda.

3. **Menampilkan Informasi Buku**  
   Menampilkan judul, penulis, dan tahun terbit dari setiap objek buku.

## 3. Rumus dan/atau Logika yang Digunakan

**a. Constructor**
```java
public soalbuku(String judul, String penulis, int tahunTerbit){
    this.judul = judul;
    this.penulis = penulis;
    this.tahunTerbit = tahunTerbit;
}
```
Constructor digunakan untuk memberikan nilai awal pada atribut objek buku. Keyword `this` digunakan untuk membedakan atribut milik class dengan parameter yang diterima oleh constructor.

**b. Method Menampilkan Informasi**
```java
public void tampilkanInfo() {
    System.out.println(" == DATA BUKU ==");
    System.out.println(" Judul : "+ judul);
    System.out.println(" Penulis : "+ penulis);
    System.out.println(" Tahun terbit : "+ tahunTerbit);
}
```
Method `tampilkanInfo()` digunakan untuk mencetak seluruh informasi buku yang tersimpan pada masing-masing objek.

**c. Pembuatan Objek**
```java
soalbuku buku1 = new soalbuku("Bahasa Pemrograman", "Ranny", 2007);
soalbuku buku2 = new soalbuku("Belajar Java", "Rahmat", 20016);
```
Program membuat dua objek dari class `soalbuku`. Setiap objek memiliki data yang berbeda sesuai dengan nilai yang diberikan ketika constructor dipanggil.

## 4. Teknologi yang Digunakan
- Bahasa Pemrograman: Java
- Library: `java.util.Scanner`
- Konsep OOP: Class, Object, Constructor, dan Method
- Output: `System.out.println()`

## 5. Cara Menjalankan Program
1. Buka file `soalbuku.java` menggunakan Visual Studio Code atau IDE Java lainnya.
2. Pastikan Java Development Kit (JDK) sudah terpasang.
3. Jalankan file `soalbuku.java`.
4. Program akan langsung menampilkan informasi dari dua objek buku.
5. Hasil informasi buku dapat dilihat melalui terminal.

## 6. Contoh Output Program
```text
 == DATA BUKU ==
 Judul            : Bahasa Pemrograman
 Penulis          : Ranny
 Tahun terbit     : 2007
 == DATA BUKU ==
 Judul            : Belajar Java
 Penulis          : Rahmat
 Tahun terbit     : 20016
```

## 7. Tujuan Program
Program ini dibuat untuk memahami penerapan konsep dasar pemrograman berorientasi objek menggunakan bahasa Java. Melalui program ini, pengguna dapat mempelajari cara membuat class, menentukan atribut, menggunakan constructor untuk memberikan nilai awal, membuat beberapa objek dari satu class, serta menampilkan data menggunakan method.
