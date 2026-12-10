import java.util.Scanner;

class Obat { // buat akses data
    private String nama;
    private int harga, stok; // datanya di-protect alias gabisa diakses langsung dri luar class
    public Obat(String n, int h, int s) { nama = n; harga = h; stok = s; } // Constructor di classnya

    // getter, buat ambil value dari data private
    public String getNama() { return nama; }
    public int getHarga() { return harga; }
    public int getStok() { return stok; }

    // Setter buat update harga & stok
    public void setHarga(int h) { harga = h; }
    public void setStok(int s) { stok = s; }
}

public class Projek5pbo {
    static Scanner in = new Scanner(System.in);

    public static void tampilMenu() { //menu buat di tampilkan
        System.out.println("\n=== APOTEK ===");
        System.out.println("1. Lihat obat");
        System.out.println("2. Tambah stok");
        System.out.println("3. Jual obat");
        System.out.println("4. Total nilai stok");
        System.out.println("5. Demo value & reference");
        System.out.println("0. Keluar");
        System.out.print("Pilih: ");
    }

    public static void tampilObat(Obat[] d) {
        for (int i = 0; i < d.length; i++) { //karna class Obat privat makanya need get buat bacanya
            System.out.println((i + 1) + ". " + d[i].getNama() + " | Rp" + d[i].getHarga() + " | stok " + d[i].getStok());
        }
    }

    public static int hitungTotal(int harga, int jumlah) {
        return harga * jumlah;
    }

    public static int hitungDiskon(int total, int jumlah) {
        return (jumlah >= 10) ? total * 10 / 100 : 0;
    }

    public static void tambahStok(Obat o, int jumlah) {
        o.setStok(o.getStok() + jumlah);//stok private, jadi ngga bisa diubah langsung make o.stok trus buat ubahnya harus lewat method set
    }

    public static void jualObat(Obat o, int jumlah) {
        if (jumlah <= 0 || jumlah > o.getStok()) {
            System.out.println("Jumlah tidak valid / stok tidak cukup!");
        } else {
            o.setStok(o.getStok() - jumlah);          // stok dikurangin
            int total = hitungTotal(o.getHarga(), jumlah);   // manggil function hitungTotal
            int diskon = hitungDiskon(total, jumlah);        // manggil function hitungDiskon
            System.out.println("Total: Rp" + total + " | Diskon: Rp" + diskon + " | Bayar: Rp" + (total - diskon));
        }
    }

    public static void naikHargaValue(int x) { x = x + 1000; } // x cuma salinan, jadi nilai aslinya di main gak berubah
    public static void naikHargaReference(Obat o) { o.setHarga(o.getHarga() + 1000); } // Reference parameter karena kirim objek, harga aslinya beneran naik

    public static int hitungNilaiStok(Obat[] d, int n) { // manggil dirinya sendiri hitung harga x stok dari obat terakhir sampai pertama
        if (n == 0) return 0; // kalau udah habis, stop di sini biar gak infinite loop
        return d[n - 1].getHarga() * d[n - 1].getStok() + hitungNilaiStok(d, n - 1);
    }

    public static void main(String[] args) {
        // Constructor; yang d[0],d[1],d[2],d[3] dihapus karena datanya udh keisi di constructor class
        Obat[] d = {
            new Obat("Paracetamol", 5000, 100),
            new Obat("Amoxicillin", 12000, 50),
            new Obat("Vitamin C", 25000, 5),
            new Obat("Dexametason", 10000, 150)
        };

        int pilih, no;
        do {
            tampilMenu();
            pilih = in.nextInt(); //simpen data mirip cin
            if (pilih == 1) {
                tampilObat(d);
            } else if (pilih == 2 || pilih == 3 || pilih == 5) {
                System.out.print("Nomor obat (1-4): ");
                no = in.nextInt() - 1; // dikurangin 1 karena index array mulai dari 0
                if (no < 0 || no > 3) {
                    System.out.println("Nomor obat salah!");
                } else if (pilih == 2) {
                    System.out.print("Jumlah tambah: ");
                    tambahStok(d[no], in.nextInt());
                } else if (pilih == 3) {
                    System.out.print("Jumlah beli: ");
                    jualObat(d[no], in.nextInt());
                } else {
                    // buat bandingin value vs reference parameter
                    int h = d[no].getHarga();
                    naikHargaValue(h);
                    System.out.println("Value: Rp" + h + " (tidak berubah)");
                    naikHargaReference(d[no]); // objek asli yang diubah, jadi harganya naik
                    System.out.println("Reference: Rp" + d[no].getHarga() + " (berubah)");
                }
            } else if (pilih == 4) {
                System.out.println("Total nilai stok: Rp" + hitungNilaiStok(d, 4));
            } else if (pilih != 0) {
                System.out.println("Menu salah!");
            }
        } while (pilih != 0);
    }
}
