# 📝 Program Penilaian Mahasiswa

## 1. Deskripsi Program
Program Penilaian Mahasiswa merupakan program berbasis Java yang dirancang untuk mengelola data nilai mahasiswa. Program ini memiliki atribut berupa nama, NIM, nilai tugas, nilai UTS, dan nilai UAS.

Program menggunakan konsep Object-Oriented Programming (OOP), seperti class, object, constructor, encapsulation, getter, dan method. Selain itu, terdapat method untuk menghitung nilai akhir, melakukan validasi nilai, serta menentukan status kelulusan mahasiswa berdasarkan nilai akhir.

Namun, kode yang tersedia saat ini masih berupa kerangka program. Beberapa method belum selesai diimplementasikan dan bagian `main()` belum berisi proses untuk menjalankan penilaian secara lengkap.

## 2. Fitur Program
Berdasarkan method yang sudah dibuat, program dirancang untuk memiliki fitur berikut:

1. **Menyimpan Data Mahasiswa**  
   Menyimpan nama, NIM, nilai tugas, nilai UTS, dan nilai UAS.

2. **Mengakses Nilai Mahasiswa**  
   Menggunakan getter untuk mengambil nilai tugas, UTS, dan UAS yang bersifat private.

3. **Menghitung Nilai Akhir**  
   Menghitung nilai akhir mahasiswa berdasarkan bobot nilai tugas, UTS, dan UAS.

4. **Validasi Nilai**  
   Memeriksa apakah nilai yang dimasukkan berada dalam rentang 0 sampai 100.

5. **Menentukan Status Kelulusan**  
   Menentukan status mahasiswa berdasarkan nilai akhir. Mahasiswa dinyatakan lulus apabila nilai akhir minimal 60.

## 3. Rumus dan/atau Logika yang Digunakan

**a. Constructor**
```java
public soalnilai(String nama, String nim, double nilaiTugas, double nilaiUTS, double nilaiUAS){
    this.nama = nama;
    this.nim = nim;
    this.nilaiTugas = nilaiTugas;
    this.nilaiUTS = nilaiUTS;
    this.nilaiUAS = nilaiUAS;
}
```
Constructor digunakan untuk memberikan nilai awal pada atribut mahasiswa ketika objek dibuat. Keyword `this` digunakan untuk menghubungkan parameter dengan atribut yang dimiliki oleh class.

**b. Getter**
```java
public double getNilaiTugas(){
    return nilaiTugas;
}
```
Getter digunakan untuk mengambil nilai dari atribut yang bersifat private. Program menyediakan getter untuk nilai tugas, UTS, dan UAS.

**c. Menghitung Nilai Akhir**
```java
double hitungNilaiAkhir = (nilaiTugas * 0.3) + (nilaiUTS * 0.3) + (nilaiUAS * 0.4);
```
Perhitungan nilai akhir menggunakan bobot sebagai berikut:
- Nilai tugas sebesar 30%.
- Nilai UTS sebesar 30%.
- Nilai UAS sebesar 40%.

**d. Validasi Nilai**
```java
if(nilai < 0 || nilai > 100){
    System.out.println("Nilai tidak valid");
}
```
Percabangan digunakan untuk memeriksa apakah nilai kurang dari 0 atau lebih dari 100. Jika salah satu kondisi terpenuhi, program akan menampilkan pesan bahwa nilai tidak valid.

**e. Menentukan Status Kelulusan**
```java
if(hitungNilaiAkhir >= 60){
    System.out.println("LULUS");
}else if(hitungNilaiAkhir < 60){
    System.out.println("MAAF ANDA TIDAK LULUS");
}
```
Program menggunakan percabangan `if-else if` untuk menentukan status kelulusan. Jika nilai akhir minimal 60, mahasiswa dinyatakan lulus. Jika kurang dari 60, mahasiswa dinyatakan tidak lulus.

## 4. Teknologi yang Digunakan
- Bahasa Pemrograman: Java
- Library: `java.util.Scanner`
- Konsep OOP: Class, Object, Constructor, Encapsulation, dan Getter
- Konsep Tambahan: Method, Percabangan, dan Perhitungan Aritmatika

## 5. Cara Menjalankan Program
1. Buka file `soalnilai.java` menggunakan Visual Studio Code atau IDE Java lainnya.
2. Pastikan Java Development Kit (JDK) sudah terpasang.
3. Jalankan file `soalnilai.java`.
4. Perlu diperhatikan bahwa kode saat ini belum memiliki proses utama untuk menjalankan penilaian mahasiswa secara lengkap.
5. Beberapa method masih perlu dilengkapi agar program dapat melakukan perhitungan dan menampilkan hasil penilaian secara utuh.

## 6. Contoh Logika Output Program

**a. Jika Nilai Akhir Minimal 60**
```text
LULUS
```

**b. Jika Nilai Akhir Kurang dari 60**
```text
MAAF ANDA TIDAK LULUS
```

**c. Jika Nilai Tidak Valid**
```text
Nilai tidak valid
```

Output di atas merupakan contoh pesan yang sudah ditentukan dalam method program. Kode saat ini belum menghubungkan seluruh proses tersebut melalui method `main()`.

## 7. Tujuan Program
Program ini dibuat untuk memahami penerapan konsep OOP dalam pengolahan data penilaian mahasiswa. Melalui program ini, pengguna dapat mempelajari penggunaan atribut private, constructor, getter, perhitungan nilai berdasarkan bobot, validasi data, serta percabangan untuk menentukan status kelulusan mahasiswa.
