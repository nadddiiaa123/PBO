import java.util.Scanner;

public class projek3pbo {
   //data obatny
    static String[] nama = {"Paracetamol", "Amoxicillin", "Vitamin_C", "Dexametason"};
    static int[] harga = {5000, 12000, 25000, 10000};
    static int[] stok = {100, 50, 30, 150};

    static void tampilObat() {
        for (int i = 0; i < nama.length; i++) { //perulangan
            System.out.println((i + 1) + ". " + nama[i] + " | Rp" + harga[i] + " | stok " + stok[i]);
        }
    }
    //barang yang keluar
    static long hitungBayar(int hargaSatuan, int jumlah) {
        double total = hargaSatuan * jumlah;
        if (jumlah >= 2) {
            total = total * 0.9;
        }
        return Math.round(total);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int pilih;
        do {
            System.out.println("\n=== APOTEK ===");
            System.out.println("1. Lihat obat");
            System.out.println("2. Obat yang terjual");
            System.out.println("3. Tambah stok");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = in.nextInt();

            switch (pilih) { // Control statement: switch - break
                case 1:
                    tampilObat();
                    break;
                case 2:
                    System.out.print("Nomor obat (1-" + nama.length + "): ");
                    int no = in.nextInt() - 1;
                    System.out.print("Jumlah beli: ");
                    int beli = in.nextInt();
                    if (no < 0 || no >= nama.length || beli <= 0) { // validasi input
                        System.out.println("Input salah!");
                    } else if (beli > stok[no]) {
                        System.out.println("Stok tidak cukup!");
                    } else {
                        System.out.println("Bayar: Rp" + hitungBayar(harga[no], beli));
                        stok[no] -= beli;
                    }
                    break;
                case 3:
                    System.out.print("Nomor obat (1-" + nama.length + "): ");
                    int n = in.nextInt() - 1;
                    System.out.print("Jumlah tambah: ");
                    int tambah = in.nextInt();
                    if (n < 0 || n >= nama.length || tambah <= 0) {
                        System.out.println("Input salah!");
                    } else {
                        stok[n] += tambah;
                        System.out.println("Stok sekarang: " + stok[n]);
                    }
                    break;
                case 0:
                    System.out.println("Selesai.");
                    break;
                default:
                    System.out.println("Menu salah!");
            }
        } while (pilih != 0);
        in.close();
    }
}
        