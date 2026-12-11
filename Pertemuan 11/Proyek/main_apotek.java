import java.util.InputMismatchException;
import java.util.Scanner;

public class main_apotek{
    static Scanner in = new Scanner(System.in); // Membaca input dari pengguna

    public static void tampilMenu() { // Menampilkan pilihan menu
        System.out.println("\n=== APOTEK ===");
        System.out.println("1. Lihat obat");
        System.out.println("2. Tambah stok");
        System.out.println("3. Jual obat");
        System.out.println("4. Total nilai stok");
        System.out.println("5. Demo value & reference");
        System.out.println("6. Demo inheritance");
        System.out.println("7. Demo polymorphism");
        System.out.println("8. Demo exception handling");
        System.out.println("0. Keluar");
        System.out.print("Pilih: ");
    }

    public static void tampilObat(Obat[] d) { // Menampilkan semua data obat dalam array
        for (int i = 0; i < d.length; i++) // Mengulang data dari awal sampai akhir
            System.out.println((i + 1) + ". " + d[i].getNama()
                + " | Rp" + d[i].getHarga()
                + " | stok " + d[i].getStok());
    }

    public static int hitungTotal(int harga, int jumlah) {
        return harga * jumlah; // Mengalikan harga dengan jumlah obat
    }

    public static int hitungDiskon(int total, int jumlah) {
        return (jumlah >= 10) ? total * 10 / 100 : 0; //Diskon berlaku jika beli minimal sepuluh
    }

    public static void tambahStok(Obat o, int jumlah) {
        try {
            o.setStok(o.getStok() + jumlah); //Menambahkan jumlah ke stok lama
        } catch (IllegalArgumentException e) { // jika stok jadi negatif
            System.out.println("Gagal tambah stok: " + e.getMessage());
        }
    }

    public static void jualObat(Obat o, int jumlah) {
        if (jumlah <= 0 || jumlah > o.getStok()) { //Mengecek jumlah beli dan stok
            System.out.println("Jumlah tidak valid / stok tidak cukup!");
        } else {
            o.setStok(o.getStok() - jumlah); // Mengurangi stok setelah berhasil dijual

            int total = hitungTotal(o.getHarga(), jumlah); // Menghitung total harga
            int diskon = hitungDiskon(total, jumlah); // Menghitung diskon pembelian

            System.out.println("Total: Rp" + total
                + " | Diskon: Rp" + diskon
                + " | Bayar: Rp" + (total - diskon));
        }
    }

    public static void naikHargaValue(int x) {
        x = x + 1000; // Mengubah nilai x hanya di dalam method
    }

    public static void naikHargaReference(Obat o) {
        o.setHarga(o.getHarga() + 1000); //Mengubah harga pada objek yang sama
    }

    public static int hitungNilaiStok(Obat[] d, int n) { // itung total nilai semua stok
        if (n == 0) return 0; // berhentiin rekursif kalau data udh habis

        return d[n - 1].getHarga() * d[n - 1].getStok()
            + hitungNilaiStok(d, n - 1); //jumlah nilai stok secara bertahap
    }

    public static void tampilInheritance() { // Menampilkan contoh class turunan
        ObatBebas b1 = new ObatBebas(
            "Paracetamol Sirup", 15000, 20, "Demam"
        );

        ObatResep r1 = new ObatResep(
            "Dexametason", 10000, 150, 5
        );

        Antibiotik a1 = new Antibiotik(
            "Amoxicillin", 12000, 50, 500, 7
        );

        System.out.println("=== Obat Bebas ===");
        System.out.println("Nama     : " + b1.getNama());
        System.out.println("Harga    : Rp" + b1.getHarga());
        System.out.println("Stok     : " + b1.getStok());
        System.out.println("Kegunaan : " + b1.getKegunaan());

        System.out.println("\n=== Obat Resep ===");
        System.out.println("Nama     : " + r1.getNama());
        System.out.println("Harga    : Rp" + r1.getHarga());
        System.out.println("Dosis    : " + r1.getDosisMg() + " mg");

        System.out.println("\n=== Antibiotik ===");
        System.out.println("Nama     : " + a1.getNama());
        System.out.println("Harga    : Rp" + a1.getHarga());
        System.out.println("Dosis    : " + a1.getDosisMg() + " mg");
        System.out.println("Lama     : " + a1.getLamaHari() + " hari");
    }

    public static void tampilPolymorphism() { // Menampilkan contoh polymorphism
        // Satu array bertipe Obat, tetapi isinya objek dari class yang berbeda
        Obat[] daftar = {
            new Obat("Paracetamol", 5000, 100),
            new ObatBebas("Paracetamol Sirup", 15000, 20, "Demam"),
            new ObatResep("Dexametason", 10000, 150, 5),
            new Antibiotik("Amoxicillin", 12000, 50, 500, 7)
        };

        for (int i = 0; i < daftar.length; i++) {
            System.out.println("\n--- Obat " + (i + 1) + " ---");
            daftar[i].tampilInfo(); // Method sama, hasilnya beda sesuai jenis objek
        }
    }

    // try, catch + multi-catch: ulangi input sampai nomor obat valid
    public static int bacaNomorObat(Obat[] d) {
        int no;

        while (true) { // mengulang terus jika input tidak valid
            try {
                System.out.print("Nomor obat (1-" + d.length + "): ");
                no = in.nextInt() - 1; // bisa error jika input bukan angka
                System.out.println("Obat dipilih: " + d[no].getNama()); // bisa error jika nomor di luar array
                break; // keluar dari while jika input sudah valid

            } catch (InputMismatchException e) { // input bukan angka
                System.out.println("Input harus berupa angka!");
                in.nextLine(); // membersihkan input yang salah

            } catch (ArrayIndexOutOfBoundsException e) { // nomor di luar indeks array
                System.out.println("Nomor obat tidak ada! Pilih 1-" + d.length);
            }
        }
        return no;
    }

    // throw + throws: melontarkan exception jika jumlah beli tidak valid
    public static void jualObatAman(Obat o, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah beli harus lebih dari 0!");
        }
        if (jumlah > o.getStok()) {
            throw new Exception("Stok tidak cukup! Stok tersedia: " + o.getStok());
        }

        o.setStok(o.getStok() - jumlah); // Mengurangi stok setelah berhasil dijual

        int total = hitungTotal(o.getHarga(), jumlah); // Menghitung total harga
        int diskon = hitungDiskon(total, jumlah); // Menghitung diskon pembelian

        System.out.println("Total: Rp" + total
            + " | Diskon: Rp" + diskon
            + " | Bayar: Rp" + (total - diskon));
    }

    // Demo try..catch..finally dan catch (Exception e)
    public static void tampilException(Obat[] d) {
        int no = bacaNomorObat(d); // sudah dijamin valid

        try {
            System.out.print("Jumlah beli: ");
            int jumlah = in.nextInt(); // bisa error jika input bukan angka
            jualObatAman(d[no], jumlah); // bisa melontarkan exception

        } catch (InputMismatchException e) { // input bukan angka
            System.out.println("Jumlah harus berupa angka!");
            in.nextLine(); // membersihkan input yang salah

        } catch (Exception e) { // menangkap exception lain (hasil throw)
            System.out.println("Terjadi exception : " + e.getClass().getName());
            System.out.println("Pesan            : " + e.getMessage());

        } finally {
            System.out.println("Proses demo exception selesai."); // selalu dijalankan
        }
    }

    public static void main(String[] args) {

        // Data obat disimpan didalam array
        Obat[] d = {
            new Obat("Paracetamol", 5000, 100),
            new Obat("Amoxicillin", 12000, 50),
            new Obat("Vitamin C", 25000, 5),
            new Obat("Dexametason", 10000, 150)
        };

        int pilih, no;

        do {
            tampilMenu(); // Memanggil menu setiap kali perulangan
            pilih = in.nextInt(); //Membaca pilihan pengguna

            if (pilih == 1) {
                tampilObat(d); //Memanggil method untuk melihat obat

            } else if (pilih == 2 || pilih == 3 || pilih == 5) {

                System.out.print("Nomor obat (1-4): ");
                no = in.nextInt() - 1; //Menyesuaikan nomor pilihan dengan indeks array

                if (no < 0 || no > 3) {
                    System.out.println("Nomor obat salah!");

                } else if (pilih == 2) {

                    System.out.print("Jumlah tambah: ");
                    tambahStok(d[no], in.nextInt()); //Memanggil method tambah stok

                } else if (pilih == 3) {

                    System.out.print("Jumlah beli: ");
                    jualObat(d[no], in.nextInt()); // Memanggil method penjualan

                } else {

                    // Demo value dan reference
                    int h = d[no].getHarga(); // Mengambil harga awal obat

                    naikHargaValue(h);
                    System.out.println("Value: Rp" + h
                        + " (tidak berubah)");

                    naikHargaReference(d[no]);
                    System.out.println("Reference: Rp"
                        + d[no].getHarga() + " (berubah)");
                }

            } else if (pilih == 4) {

                System.out.println("Total nilai stok: Rp"
                    + hitungNilaiStok(d, 4)); // Memanggil perhitungan rekursif

            } else if (pilih == 6) {

                tampilInheritance(); // Menampilkan hasil inheritance

            } else if (pilih == 7) {

                tampilPolymorphism(); // Menampilkan hasil polymorphism

            } else if (pilih == 8) {

                tampilException(d); // Menampilkan demo exception handling

            } else if (pilih != 0) {

                System.out.println("Menu salah!");
            }

        } while (pilih != 0); // Mengulang menu selama belum memilih keluar
    }
}