import java.util.Scanner;

public class Projek4pbo {

    static Scanner in = new Scanner(System.in);

    public static void tampilMenu() {
        System.out.println("\n=== APOTEK ===");
        System.out.println("1. Lihat obat");
        System.out.println("2. Tambah stok");
        System.out.println("3. Jual obat");
        System.out.println("4. Total nilai stok");
        System.out.println("0. Keluar");
        System.out.print("Pilih: ");
    }

    public static void tampilObat(String[] nama, int[] harga, int[] stok) { //tampilObat adalah Function, String[] nama, int[] harga, int[] stok adalah Parameter
        for (int i = 0; i < 4; i++) {
            System.out.println((i + 1) + ". " + nama[i] + " | Rp" + harga[i] + " | stok " + stok[i]);
        }
    }

    public static int hitungTotal(int harga, int jumlah) { //hitungTotal adalah Function, int harga, int jumlah adalah Parameter
        return harga * jumlah;
    }

    public static int hitungDiskon(int total, int jumlah) { //hitungDiskon adalah Function, int total, int jumlah adalah Parameter
        if (jumlah >= 10) {
            return total * 10 / 100;   // diskon 10%
        }
        return 0;
    }

    public static void tambahStok(int[] stok, int no, int jumlah) { //tambahStok adalah Function, int[] stok, int no, int jumlah adalah Parameter
        stok[no] = stok[no] + jumlah;
    }

    public static void jualObat(int[] harga, int[] stok, int no, int jumlah) { //jualObat adalah Function, int[] harga, int[] stok, int no, int jumlah adalah Parameter
        if (jumlah <= 0 || jumlah > stok[no]) {
            System.out.println("Jumlah tidak valid / stok tidak cukup!");
        } else {
            int total = hitungTotal(harga[no], jumlah);
            int diskon = hitungDiskon(total, jumlah);
            stok[no] = stok[no] - jumlah;
            System.out.println("Total  : Rp" + total);
            System.out.println("Diskon : Rp" + diskon);
            System.out.println("Bayar  : Rp" + (total - diskon));
        }
    }

    public static int hitungNilaiStok(int[] harga, int[] stok, int n) { //hitungNilaiStok adalah Function, int[] harga, int[] stok, int n adalah Parameter
        if (n == 0) {
            return 0;   
        }
        return harga[n - 1] * stok[n - 1] + hitungNilaiStok(harga, stok, n - 1);
    }

    public static void main(String[] args) {
        String[] nama = {"Paracetamol", "Amoxicillin", "Vitamin C", "Dexametason"};
        int[] harga = {5000, 12000, 25000, 10000};
        int[] stok = {100, 50, 5, 150};

        int pilih;
        do {
            tampilMenu();
            pilih = in.nextInt();

            if(pilih == 1) {
                tampilObat(nama, harga, stok);
            } 
            else if (pilih == 2 || pilih == 3) {
                System.out.print("Nomor obat (1-4): ");
                int no = in.nextInt() - 1;
                if (no < 0 || no > 3) {
                    System.out.println("Nomor obat salah!");
                } 
                else if (pilih == 2) {
                    System.out.print("Jumlah beli: ");
                    jualObat(harga, stok, no, in.nextInt());
                } 
                else {
                    System.out.print("Jumlah tambah: ");
                    tambahStok(stok, no, in.nextInt());
                    System.out.println("Stok sekarang: " + stok[no]);
                }
            } 
            else if (pilih == 4) {
                System.out.println("Total nilai stok: Rp" + hitungNilaiStok(harga, stok, 4));
            } 
            else if (pilih == 0) {
                System.out.println("Selesai.");
            } 
            else {
                System.out.println("Menu salah!");
            }
        } while (pilih != 0);
    }
}
