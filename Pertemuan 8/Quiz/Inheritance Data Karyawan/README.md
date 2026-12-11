# Quiz 1 Pertemuan 8 – Inheritance Java

## 📌 Deskripsi Program
Program ini merupakan penerapan konsep **Inheritance (Pewarisan)** dalam Java dengan menggunakan contoh data karyawan. Program menggambarkan bagaimana sebuah class dapat mewariskan atribut kepada class turunannya.

Pada program ini terdapat tiga jenis hubungan pewarisan, yaitu Single Inheritance, Hierarchical Inheritance, dan Multilevel Inheritance.

## 🗂️ Struktur Class

1. **Employee (Super Class)**
   - Merupakan class induk yang memiliki atribut:
     - `name` = Budi
     - `salary` = 7.000.000

2. **Developer (Sub Class)**
   - Merupakan turunan dari class Employee.
   - Memiliki atribut tambahan:
     - `language` = Java
     - `bonus` = 2.000.000

3. **Cashier (Sub Class)**
   - Merupakan turunan kedua dari class Employee.
   - Memiliki atribut tambahan:
     - `shift` = 2
     - `allowance` = 500.000

4. **SeniorDeveloper (Sub Class)**
   - Merupakan turunan dari class Developer.
   - Mewarisi atribut dari Developer dan Employee.
   - Memiliki atribut tambahan:
     - `projectBonus` = 3.000.000

## ⚙️ Konsep Inheritance yang Digunakan

- **Single Inheritance:** Developer mewarisi class Employee.
- **Hierarchical Inheritance:** Developer dan Cashier sama-sama mewarisi class Employee.
- **Multilevel Inheritance:** SeniorDeveloper mewarisi Developer, yang sebelumnya mewarisi Employee.

## 💻 Output Program

Program menampilkan informasi dari tiga objek, yaitu:

- Developer: menampilkan nama, gaji, bahasa pemrograman, dan bonus.
- Cashier: menampilkan nama, gaji, shift, dan tunjangan.
- Senior Developer: menampilkan nama, gaji, bahasa pemrograman, bonus, dan bonus proyek.

## 🎯 Tujuan Pembelajaran

Memahami konsep Inheritance dalam Java, khususnya cara menggunakan `extends` untuk mewariskan atribut dari class induk ke class turunan sehingga kode menjadi lebih terstruktur dan dapat digunakan kembali.
