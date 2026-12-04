import java.util.Scanner;

class Obat {// buat akses data
    private String nama;
    private int harga, stok;   // datanya di-protect alias gabisa diakses lngsung dri luar class
    public Obat(String n, int h, int s) { // Constructor di classnya
        nama = n; harga = h; stok = s; 
    } 

    // getter, buat ambil value dari data private
    public String getNama() { 
        return nama; 
    }

    public int getHarga() { 
        return harga; 
    }
    public int getStok() { 
        return stok; 
    }
    
    // Setter buat update harga & stok
    public void setHarga(int h) { 
        harga = h; 
    }
    public void setStok(int s) { 
        stok = s; 
    }
}

class ObatBebas extends Obat { //extends artinya mewarisi Obat, jadi nama, harga, stok ikut kebawa
    private String kegunaan; //data punya ObatBebas sendiri
    public ObatBebas(String n, int h, int s, String k) {
        super(n, h, s); //super buat kirim nama, harga, stok ke constructor Obat, harus paling atas
        kegunaan = k;
    }
    public String getKegunaan() { return kegunaan; }
}

class ObatResep extends Obat { //anak kedua dari Obat, jadi Obat punya 2 anak (hierarchical)
    private int dosisMg; //data punya ObatResep sendiri
    public ObatResep(String n, int h, int s, int d) {
        super(n, h, s); //kirim data warisan ke constructor Obat
        dosisMg = d;
    }
    public int getDosisMg() { return dosisMg; }
}

class Antibiotik extends ObatResep { //cucu, mewarisi ObatResep sekalian Obat (multilevel)
    private int lamaHari; // data punya Antibiotik sendiri
    public Antibiotik(String n, int h, int s, int d, int l) { 
        super(n, h, s, d); // kirim data ke constructor ObatResep, nanti diteruskan ke Obat
        lamaHari = l;
    }
    public int getLamaHari() { return lamaHari; }
}

public class projek8pbo {
    static Scanner in = new Scanner(System.in);  
    
    public static void tampilMenu() { //menu buat di tampilkan
        System.out.println("\n=== APOTEK ===");
        System.out.println("1. Lihat obat");
        System.out.println("2. Tambah stok");
        System.out.println("3. Jual obat");
        System.out.println("4. Total nilai stok");
        System.out.println("5. Demo value & reference");
        System.out.println("6. Demo inheritance");
        System.out.println("0. Keluar");
        System.out.print("Pilih: ");
    }

    public static void tampilObat(Obat[] d) {
        for (int i = 0; i < d.length; i++) //karna class obat privat mangkanya need get buat bacanya
            System.out.println((i + 1) + ". " + d[i].getNama() + " | Rp" + d[i].getHarga() + " | stok " + d[i].getStok());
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
            o.setStok(o.getStok() - jumlah);                    // stok dikurangin
            int total = hitungTotal(o.getHarga(), jumlah);      // manggil function hitungTotal
            int diskon = hitungDiskon(total, jumlah);           // manggil function hitungDiskon
            System.out.println("Total: Rp" + total + " | Diskon: Rp" + diskon + " | Bayar: Rp" + (total - diskon));
        }
    }
  
    public static void naikHargaValue(int x) { x = x + 1000; }      // x cuma salinan, jadi nilai aslinya di main gak berubah
    public static void naikHargaReference(Obat o) { o.setHarga(o.getHarga() + 1000); }    // Reference parameter karena kirim objek, harga aslinya beneran naik
    public static int hitungNilaiStok(Obat[] d, int n) {// manggil dirinya sendiri hitung harga x stok dari obat terakhir sampai pertama
        if (n == 0) return 0;   //kalau udah habis, stop di sini biar gak infinite loop
        return d[n - 1].getHarga() * d[n - 1].getStok() + hitungNilaiStok(d, n - 1);
    }

    public static void tampilInheritance() { // buat nampilin contoh inheritance, jadi di main tinggal manggil
        ObatBebas b1 = new ObatBebas("Paracetamol Sirup", 15000, 20, "Demam");  // objek dari anak pertama
        ObatResep r1 = new ObatResep("Dexametason", 10000, 150, 5);             // objek dari anak kedua
        Antibiotik a1 = new Antibiotik("Amoxicillin", 12000, 50, 500, 7);       // objek dari cucu

        System.out.println("=== Obat Bebas ===");
        System.out.println("Nama     : " + b1.getNama());      // diwarisin dari Obat
        System.out.println("Harga    : Rp" + b1.getHarga());   // diwarisin dari Obat
        System.out.println("Stok     : " + b1.getStok());      // diwarisin dari Obat
        System.out.println("Kegunaan : " + b1.getKegunaan());  // punya ObatBebas

        System.out.println("\n=== Obat Resep ===");
        System.out.println("Nama     : " + r1.getNama());      // diwarisin dari Obat
        System.out.println("Harga    : Rp" + r1.getHarga());   // diwarisin dari Obat
        System.out.println("Dosis    : " + r1.getDosisMg() + " mg"); // punya ObatResep

        System.out.println("\n=== Antibiotik ===");
        System.out.println("Nama     : " + a1.getNama());      // dari Obat (kakek)
        System.out.println("Harga    : Rp" + a1.getHarga());   // dari Obat (kakek)
        System.out.println("Dosis    : " + a1.getDosisMg() + " mg"); // dari ObatResep (induk)
        System.out.println("Lama     : " + a1.getLamaHari() + " hari"); // punya Antibiotik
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
                no = in.nextInt() - 1;   // dikurang 1 karena index array mulai dari 0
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
                    naikHargaReference(d[no]);   // objek asli yang diubah, jadi harganya naik
                    System.out.println("Reference: Rp" + d[no].getHarga() + " (berubah)");
                }
            } else if (pilih == 4) {
                System.out.println("Total nilai stok: Rp" + hitungNilaiStok(d, 4)); 
            } else if (pilih == 6) {
                tampilInheritance();   // manggil function tampilInheritance
            } else if (pilih != 0) {
                System.out.println("Menu salah!");
            }
        } while (pilih != 0);
    }
}