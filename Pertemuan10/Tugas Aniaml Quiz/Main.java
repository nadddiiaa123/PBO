package Pertemuan10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Berapa hewan yang ingin dimasukkan? ");
        int jumlah = input.nextInt();
        input.nextLine();   // membuang sisa Enter setelah angka

        Animal[] daftarHewan = new Animal[jumlah];

        for (int i = 0; i < jumlah; i++) { //ngulang sebanyak jumlah hewan yang diminta
            System.out.println("\n == Hewan ke-" + (i + 1) + " ==");
            System.out.println("1. Herbivora");
            System.out.println("2. Karnivora");
            System.out.println("3. Omnivora");
            System.out.println("4. Insektivora");
            System.out.print("Pilih jenis (1-4): ");
            int pilihan = input.nextInt();
            input.nextLine();

            //data yang sama buat semua jenis ditanya dulu disini
            System.out.print("Nama    : ");
            String nama = input.nextLine();
            System.out.print("Umur    : ");
            int umur = input.nextInt();
            input.nextLine();
            System.out.print("Habitat : ");
            String habitat = input.nextLine();

            if (pilihan == 1) {
                System.out.print("Jumlah ruang lambung : ");
                int lambung = input.nextInt();
                input.nextLine();
                daftarHewan[i] = new Herbivora(nama, umur, habitat, lambung); // semua objek disimpen ke array yang sama yaitu daftar hewan
            } else if (pilihan == 2) {
                System.out.print("Kecepatan lari (km/jam) : ");
                int kecepatan = input.nextInt();
                input.nextLine();
                daftarHewan[i] = new Karnivora(nama, umur, habitat, kecepatan);
            } else if (pilihan == 3) {
                System.out.print("Makanan favorit : ");
                String favorit = input.nextLine();
                daftarHewan[i] = new Omnivora(nama, umur, habitat, favorit);
            } else {
                System.out.print("Panjang lidah (cm) : ");
                int lidah = input.nextInt();
                input.nextLine();
                daftarHewan[i] = new Insektivora(nama, umur, habitat, lidah);
            }
        }

        System.out.println("\n===== DATA HEWAN =====");
        for (Animal hewan : daftarHewan) {
            System.out.println();
            hewan.tampilkanInfo();
            hewan.makan();      //hasilnya berbeda sesuai objek
            hewan.bersuara();   //hasilnya berbeda sesuai objek
        }

        System.out.println("\n===== CONTOH HAK AKSES ====="); //bagian ini buat nunjukin hak akses tiap atribut
        Animal contoh = daftarHewan[0];
        System.out.println("Nama    : " + contoh.nama);
        System.out.println("Makanan : " + contoh.makanan);  //makanan protected tapi tetap bisa disini karena Main satu package sama Animal

        // Atribut private harus lewat getter dan setter
        System.out.print("Masukkan umur baru untuk " + contoh.nama + " : ");
        int umurBaru = input.nextInt();
        contoh.setUmur(umurBaru);
        System.out.println("Umur    : " + contoh.getUmur() + " tahun"); //kalo umur baru yang dimasukin negatif setUmur bakal nolak dan umur lama tetap dipake

        input.close();
    }
}