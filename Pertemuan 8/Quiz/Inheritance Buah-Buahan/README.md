# Quiz 2 Pertemuan 8 – Inheritance Java

## 📌 Deskripsi Program
Program ini merupakan penerapan konsep **Inheritance (Pewarisan)** dalam Java dengan menggunakan contoh objek buah-buahan. Program menunjukkan bagaimana class turunan dapat mewarisi atribut dan method dari class induknya.

Program ini menerapkan konsep Hierarchical Inheritance dan Multilevel Inheritance.

## 🗂️ Struktur Class

1. **Fruits (Super Class)**
   - Merupakan class induk yang memiliki:
     - Atribut `type` = Buah
     - Method `showInfo()` untuk menampilkan informasi jenis buah.

2. **Mangga (Sub Class)**
   - Merupakan turunan dari class Fruits.
   - Memiliki atribut tambahan:
     - `color` = Hijau
   - Memiliki method `showColor()` untuk menampilkan warna mangga.

3. **Citrus (Sub Class)**
   - Merupakan turunan kedua dari class Fruits.
   - Memiliki atribut tambahan:
     - `taste` = Manis Asam
   - Memiliki method `showTaste()` untuk menampilkan rasa.

4. **Kiwi (Sub Class)**
   - Merupakan turunan dari class Citrus.
   - Mewarisi atribut dan method dari Citrus serta Fruits.
   - Memiliki atribut tambahan:
     - `vitaminC` = 75
   - Memiliki method `showVitamin()` untuk menampilkan kandungan vitamin C.

## ⚙️ Konsep Inheritance yang Digunakan

- **Hierarchical Inheritance:** Class Mangga dan Citrus sama-sama mewarisi class Fruits.
- **Multilevel Inheritance:** Class Kiwi mewarisi Citrus, sedangkan Citrus mewarisi Fruits.

## 💻 Output Program

Program menampilkan informasi dari dua objek, yaitu:

- **Mangga:** Menampilkan jenis buah dan warna mangga.
- **Kiwi:** Menampilkan jenis buah, rasa, dan kandungan vitamin C.

## 🎯 Tujuan Pembelajaran

Memahami penerapan Inheritance dalam Java menggunakan atribut dan method. Selain itu, program ini bertujuan memahami bagaimana sebuah class turunan dapat menggunakan method dari class induknya tanpa harus membuat ulang method tersebut.
