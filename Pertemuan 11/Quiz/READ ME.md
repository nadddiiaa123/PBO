# Soal 1

**Output:**

```text
A
C
D
E
```

Output pertama yang muncul ialah A karna perintah `System.out.println("A")` dijalankan sebelum terjadi kesalahan. Selanjutnya, program mencoba mengakses `angka[3]`, padahal array hanya memiliki tiga elemen dengan indeks 0, 1, dan 2. Hal tersebut menyebabkan terjadinya `ArrayIndexOutOfBoundsException`.

Karena terjadi kesalahan, program langsung berpindah ke blok `catch` dan mencetak C. Oleh karena itu, baris B tidak ikut tercetak karena perintah tersebut berada setelah baris yang menyebabkan error di dalam blok `try`. Setelah blok `catch` selesai, program tetap menjalankan blok `finally` dan mencetak D. Terakhir, program melanjutkan perintah setelah blok `try-catch-finally` dan mencetak E.

# Soal 2 
### 1. 
```java
int hasil = 15 / 0;
```

**Nama Class Exception:**

`ArithmeticException`

Exception yang muncul pada kode tersebut adalah `ArithmeticException`. Kesalahan ini terjadi karena program melakukan operasi matematika berupa pembagian dengan angka nol. Dalam Java, pembagian bilangan bulat dengan nol tidak diperbolehkan karena operasi tersebut tidak menghasilkan nilai yang valid.

Pada kode tersebut, angka 15 digunakan sebagai bilangan yang dibagi, sedangkan angka 0 digunakan sebagai pembagi. Ketika program menjalankan operasi `15 / 0`, Java akan mendeteksi adanya kesalahan dalam perhitungan dan menghasilkan `ArithmeticException`.

Akibatnya, variabel `hasil` tidak mendapatkan nilai dari operasi tersebut dan program akan mengalami kesalahan saat dijalankan. Untuk menangani kondisi seperti ini, program dapat menggunakan blok `try-catch` dengan jenis exception `ArithmeticException` agar kesalahan pembagian dengan nol dapat ditangani dengan baik.

### 2. 
```java
String nama = null;
System.out.println(nama.length());
```

**Nama Class Exception:**

`NullPointerException`

Exception yang muncul pada kode tersebut adalah `NullPointerException`. Kesalahan ini terjadi ketika program mencoba menggunakan atau memanggil method dari sebuah variabel yang memiliki nilai `null`.

Pada kode tersebut, variabel `nama` dideklarasikan menggunakan tipe data `String`, tetapi tidak diberikan nilai berupa teks. Sebaliknya, variabel tersebut diberikan nilai `null`, yang berarti belum menunjuk pada objek String apa pun.

Selanjutnya, program mencoba menjalankan method `length()` untuk mengetahui jumlah karakter yang terdapat di dalam variabel `nama`. Namun, karena variabel tersebut bernilai `null`, Java tidak dapat menjalankan method tersebut.

Ketika program mencoba mengakses `nama.length()`, Java akan menghasilkan `NullPointerException`. Kesalahan ini dapat dihindari dengan memastikan variabel memiliki objek String sebelum method dipanggil atau melakukan pemeriksaan menggunakan kondisi `if` untuk memastikan nilainya tidak `null`.

### 3. 
```java
int nilai = Integer.parseInt("sepuluh");
```

**Nama Class Exception:**

`NumberFormatException`

Exception yang muncul pada kode tersebut adalah `NumberFormatException`. Kesalahan ini terjadi ketika program mencoba mengubah sebuah teks menjadi tipe data angka, tetapi isi teks tersebut tidak memiliki format angka yang sesuai.

Pada kode tersebut, method `Integer.parseInt()` digunakan untuk mengubah data bertipe String menjadi bilangan bulat atau integer. Method ini biasanya digunakan ketika program menerima angka dalam bentuk teks dan ingin menggunakannya untuk melakukan perhitungan matematika.

Namun, teks `"sepuluh"` tidak dapat dikonversi menjadi integer karena berisi huruf, bukan angka yang dapat dikenali oleh Java sebagai bilangan bulat. Meskipun kata tersebut memiliki arti sebagai angka, Java tidak secara otomatis menerjemahkan tulisan tersebut menjadi nilai numerik.

Akibatnya, ketika program menjalankan `Integer.parseInt("sepuluh")`, Java akan menghasilkan `NumberFormatException`. Untuk menghindari kesalahan ini, teks yang akan dikonversi harus memiliki format angka yang benar, seperti `"10"`, `"25"`, atau `"100"`.

### 4. 
```java
int[] data = {1, 2};
System.out.println(data[5]);
```

**Nama Class Exception:**

`ArrayIndexOutOfBoundsException`

Exception yang muncul pada kode tersebut adalah `ArrayIndexOutOfBoundsException`. Kesalahan ini terjadi ketika program mencoba mengakses elemen array menggunakan nomor indeks yang berada di luar batas jumlah elemen yang tersedia.

Pada kode tersebut, dibuat sebuah array bernama `data` yang memiliki tipe data integer dan berisi dua elemen, yaitu angka 1 dan 2. Dalam Java, indeks array selalu dimulai dari angka 0, sehingga elemen pertama memiliki indeks 0 dan elemen kedua memiliki indeks 1.

Dengan demikian, array `data` hanya memiliki indeks yang dapat diakses dari 0 sampai 1. Namun, pada perintah `System.out.println(data[5])`, program mencoba mengambil data pada indeks ke-5. Indeks tersebut tidak tersedia di dalam array karena jumlah elemennya hanya dua.

Ketika program mencoba mengakses indeks yang tidak tersedia, Java akan menghasilkan `ArrayIndexOutOfBoundsException`. Akibatnya, program tidak dapat menampilkan nilai dari indeks tersebut dan mengalami kesalahan saat dijalankan.

Untuk menghindari kesalahan ini, program harus memastikan bahwa indeks yang digunakan tidak kurang dari 0 dan tidak lebih besar atau sama dengan jumlah elemen array. Pemeriksaan dapat dilakukan menggunakan atribut `data.length` untuk mengetahui jumlah elemen yang tersedia di dalam array.

Berdasarkan keempat potongan kode tersebut, setiap kesalahan menghasilkan jenis Exception yang berbeda sesuai dengan penyebabnya. `ArithmeticException` terjadi ketika program melakukan pembagian bilangan bulat dengan nol. `NullPointerException` muncul ketika program mencoba mengakses method dari variabel yang bernilai null. `NumberFormatException` terjadi ketika teks yang dimasukkan tidak dapat dikonversi menjadi tipe data integer. Sementara itu, `ArrayIndexOutOfBoundsException` muncul ketika program mencoba mengakses indeks array yang berada di luar batas elemen yang tersedia.

# Soal 3

Didalam kode terdapat dua kesalahan pada kode tersebut yaitu:

**Urutan Blok Catch Tidak Tepat** karna Blok `catch (Exception e)` ditulis sebelum `catch (InputMismatchException e)` sehingga menyebabkan kesalahan karena `Exception` nya sendiri itu superclass dari `InputMismatchException`. Ketika blok `catch` yang lebih umum ditulis dahulu, blok `catch` yang lebih spesifik tidak dapat dijangkau. Akibatnya, program mengalami error saat proses kompilasi.

**Tidak Membersihkan Input yang Salah** ketika pengguna memasukkan teks atau karakter yang bukan angka, `nextInt()` akan menghasilkan `InputMismatchException`. Namun, kode tersebut tidak membersihkan input yang salah dari Scanner. Akibatnya, input yang sama akan terus dibaca kembali sehingga program mengalami perulangan tanpa akhir dan pengguna tidak dapat memasukkan nilai baru.

### 2. Kode yang Sudah Diperbaiki

```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.nextLine();

            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
                break;
            }
        }

        sc.close();
    }
}
```
Pada kode yang sudah diperbaiki, posisi blok `catch (InputMismatchException e)` dipindahkan ke bagian atas sebelum `catch (Exception e)`. Hal ini dilakukan karena exception yang lebih spesifik harus ditangani terlebih dahulu sebelum exception yang lebih umum. Selain itu, ditambahkan perintah `sc.nextLine()` pada blok `catch` untuk membersihkan input yang salah agar tidak dibaca kembali secara terus-menerus. Dengan begitu, pengguna dapat memasukkan angka baru setelah mendapatkan pesan kesalahan. Program juga menggunakan `break` untuk menghentikan perulangan ketika input berhasil dimasukkan atau ketika terjadi kesalahan lain yang tidak ditangani secara khusus.

Jadi pada intinya kesalahan utama pada kode awal terletak pada urutan penulisan blok `catch` dan tidak adanya proses pembersihan input yang salah. Setelah kedua bagian tersebut diperbaiki, program dapat meminta pengguna memasukkan umur secara berulang sampai mendapatkan input berupa angka yang valid.

# Soal 4

```java
public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }

        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }

        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

**Outputnya** 

```text
Error: Saldo tidak mencukupi
```

Pada program ini terdapat method `tarikSaldo()` yang digunakan untuk memproses penarikan saldo berdasarkan jumlah uang yang dimasukkan. Method tersebut memiliki dua parameter, yaitu `saldo` sebagai jumlah uang yang tersedia dan `jumlah` sebagai nominal uang yang ingin ditarik. Kata kunci `throws Exception` digunakan untuk menyatakan bahwa method dapat menghasilkan exception yang harus ditangani oleh pemanggilnya. Sementara itu, perintah `throw new Exception()` digunakan untuk melemparkan exception ketika kondisi tertentu terpenuhi. Pemeriksaan pertama dilakukan untuk memastikan jumlah penarikan lebih dari 0. Jika jumlah penarikan kurang dari atau sama dengan 0, program akan menghasilkan pesan kesalahan. Selanjutnya, program memeriksa apakah jumlah penarikan melebihi saldo yang tersedia. Jika kondisi tersebut terjadi, program akan melempar exception dengan pesan saldo tidak mencukupi.

Di bagian `main()`, method `tarikSaldo(50000, 100000)` dipanggil di dalam blok `try`. Karena jumlah penarikan sebesar 100.000 lebih besar daripada saldo sebesar 50.000, program akan menjalankan blok `catch`. Trus perintah `e.getMessage()` digunakan untuk mengambil dan menampilkan pesan kesalahan yang sebelumnya dilemparkan oleh method `tarikSaldo()`.

Kenapa program ini menggunakan konsep exception handling untuk menangani kesalahan saat melakukan penarikan saldo. Dengan menggunakan `throw`, `throws`, `try`, dan `catch`, program dapat mendeteksi kondisi penarikan yang tidak valid serta menampilkan pesan kesalahan tanpa menghentikan program secara langsung.

# Soal 5 
```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa bilangan bulat!");
                sc.nextLine();

            } catch (ArithmeticException e) {
                System.out.println("Pembagian tidak dapat dilakukan dengan nol!");

            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
```
### Output Percobaan
**1. Inputannya bukan angka**

```text
Masukkan bilangan a: sepuluh
Input harus berupa bilangan bulat!
--- Proses pengecekan selesai ---
```

**2. Pembagian nol**

```text
Masukkan bilangan a: 20
Masukkan bilangan b: 0
Pembagian tidak dapat dilakukan dengan nol!
--- Proses pengecekan selesai ---
```

**3. Kalau pembagiannya berhasil)**

```text
Masukkan bilangan a: 20
Masukkan bilangan b: 5
Hasil pembagian: 4
```

Program ini dibuat untuk melakukan operasi pembagian terhadap dua bilangan bulat yang dimasukkan oleh pengguna. Dalam prosesnya, program menggunakan konsep exception handling untuk menangani kemungkinan kesalahan ketika pengguna memberikan input. Kesalahan yang ditangani terdiri dari input yang bukan berupa angka dan pembagian dengan angka nol.

Pada bagian awal program terdapat import java.util.Scanner yang digunakan untuk memanggil class Scanner agar program dapat menerima input dari pengguna melalui keyboard. Selanjutnya, terdapat import java.util.InputMismatchException yang digunakan untuk menangani kesalahan ketika pengguna memasukkan data yang tidak sesuai dengan tipe data yang diminta. Kedua import tersebut diperlukan karena program menggunakan Scanner untuk membaca bilangan bulat dan membutuhkan penanganan khusus ketika input tidak sesuai.

Di dalam method main(), dibuat objek Scanner dengan nama sc melalui perintah Scanner sc = new Scanner(System.in). Objek ini berfungsi untuk membaca data yang dimasukkan pengguna. Setelah itu, terdapat perulangan while (true) yang membuat program terus menjalankan proses input selama kondisi tertentu belum terpenuhi. Penggunaan perulangan ini bertujuan agar pengguna dapat mencoba kembali apabila terjadi kesalahan tanpa harus menjalankan ulang program dari awal.

Di dalam perulangan tersebut terdapat blok try yang berisi proses utama program. Pertama, program menampilkan pesan untuk meminta pengguna memasukkan bilangan pertama dengan perintah System.out.print("Masukkan bilangan a: "). Kemudian, sc.nextInt() digunakan untuk membaca input dan menyimpannya ke dalam variabel a dengan tipe data integer. Proses yang sama dilakukan untuk meminta bilangan kedua dan menyimpannya ke dalam variabel b.

Setelah kedua bilangan berhasil dimasukkan, program menjalankan operasi pembagian melalui perintah int hasil = a / b. Hasil dari pembagian tersebut disimpan ke dalam variabel hasil. Jika proses pembagian berjalan tanpa kesalahan, program akan menampilkan hasilnya menggunakan System.out.println("Hasil pembagian: " + hasil). Setelah itu, terdapat perintah break yang digunakan untuk menghentikan perulangan karena proses pembagian sudah berhasil dilakukan.

Selanjutnya, terdapat blok catch (InputMismatchException e) yang bertugas menangani kesalahan ketika pengguna memasukkan data yang bukan berupa bilangan bulat. Contohnya, ketika pengguna memasukkan kata seperti "sepuluh" atau karakter lainnya, sedangkan program hanya menerima input berupa angka. Jika kondisi tersebut terjadi, program akan menampilkan pesan "Input harus berupa bilangan bulat!". Setelah pesan ditampilkan, perintah sc.nextLine() digunakan untuk membersihkan sisa input yang salah dari Scanner. Hal ini penting agar input sebelumnya tidak terus dibaca kembali ketika program mengulangi proses input. Dengan demikian, pengguna dapat memasukkan bilangan baru pada percobaan berikutnya.

Blok berikutnya adalah catch (ArithmeticException e) yang digunakan untuk menangani kesalahan dalam operasi matematika. Kesalahan ini terjadi ketika pengguna memasukkan angka nol pada variabel b, sehingga program mencoba melakukan pembagian dengan nol. Karena pembagian bilangan bulat dengan nol tidak diperbolehkan dalam Java, program akan menghasilkan ArithmeticException. Ketika kesalahan tersebut terjadi, program menampilkan pesan "Pembagian tidak dapat dilakukan dengan nol!". Setelah itu, perulangan akan berjalan kembali sehingga pengguna dapat memasukkan bilangan lain dengan nilai pembagi yang benar.

Pada bagian akhir terdapat blok finally yang berfungsi untuk menjalankan perintah tertentu setelah proses try-catch selesai. Dalam program ini, blok finally digunakan untuk menampilkan tulisan "--- Proses pengecekan selesai ---". Pesan tersebut akan selalu muncul pada setiap percobaan, baik ketika pengguna memasukkan data yang salah, melakukan pembagian dengan nol, maupun berhasil mendapatkan hasil pembagian. Hal ini karena blok finally tetap dijalankan setelah proses penanganan exception selesai.

Setelah perulangan berhenti karena pembagian berhasil dilakukan, program menjalankan sc.close() untuk menutup objek Scanner yang sebelumnya digunakan untuk membaca input. Penutupan ini dilakukan agar penggunaan sumber daya yang berkaitan dengan Scanner tidak dibiarkan terbuka setelah program selesai.

Berdasarkan program yang dibuat, penggunaan exception handling membantu program menangani kesalahan input dan operasi pembagian tanpa harus langsung menghentikan seluruh proses. InputMismatchException digunakan ketika pengguna memasukkan data yang bukan berupa bilangan bulat, sedangkan ArithmeticException digunakan ketika terjadi pembagian dengan nol. Perulangan while (true) memungkinkan pengguna mencoba kembali sampai proses pembagian berhasil dilakukan. Sementara itu, blok finally memastikan pesan pengecekan tetap ditampilkan pada setiap percobaan. Dengan adanya beberapa bagian tersebut, program dapat berjalan secara lebih teratur dan mampu menangani kesalahan yang mungkin terjadi selama pengguna memasukkan data.
