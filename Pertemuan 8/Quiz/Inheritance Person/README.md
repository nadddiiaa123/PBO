# Quiz 3 Pertemuan 8 – Inheritance Java

## 📌 Deskripsi Program
Program ini merupakan penerapan konsep **Inheritance (Pewarisan)** dalam Java dengan menggunakan contoh data seseorang, mahasiswa, dan guru.

Program menunjukkan bagaimana sebuah class dapat mewariskan atribut dan method kepada class turunannya. Selain itu, program ini menerapkan konsep Hierarchical Inheritance dan Multilevel Inheritance.

## 🗂️ Struktur Class

1. **Person (Super Class)**
   - Merupakan class induk yang memiliki:
     - Atribut `name` = Andi
     - Atribut `age` = 20
   - Memiliki method `showPerson()` untuk menampilkan nama dan umur.

2. **Student (Sub Class)**
   - Merupakan turunan dari class Person.
   - Memiliki atribut tambahan:
     - `nim` = 20260001
   - Memiliki method `showStudent()` untuk menampilkan NIM mahasiswa.

3. **Teacher (Sub Class)**
   - Merupakan turunan kedua dari class Person.
   - Memiliki atribut tambahan:
     - `subject` = Pemrograman Java
   - Memiliki method `showTeacher()` untuk menampilkan mata pelajaran yang diajarkan.

4. **GraduateStudent (Sub Class)**
   - Merupakan turunan dari class Student.
   - Mewarisi atribut dan method dari Student serta Person.
   - Memiliki atribut tambahan:
     - `thesis` = Sistem Informasi Akademik
   - Memiliki method `showThesis()` untuk menampilkan judul skripsi.

## ⚙️ Konsep Inheritance yang Digunakan

- **Hierarchical Inheritance:** Class Student dan Teacher sama-sama mewarisi class Person.
- **Multilevel Inheritance:** Class GraduateStudent mewarisi Student, sedangkan Student mewarisi Person.

## 💻 Output Program

Program menampilkan informasi dari dua objek, yaitu:

- **Teacher:** Menampilkan nama, umur, dan mata pelajaran yang diajarkan.
- **Graduate Student:** Menampilkan nama, umur, NIM, dan judul skripsi.

## 🎯 Tujuan Pembelajaran

Memahami konsep Inheritance dalam Java melalui hubungan antara class induk dan class turunan. Program ini juga menunjukkan bahwa class turunan dapat menggunakan atribut dan method dari beberapa tingkatan pewarisan tanpa perlu menuliskan ulang kode yang sudah tersedia.
