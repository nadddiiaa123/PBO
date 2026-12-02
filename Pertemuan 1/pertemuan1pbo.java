import java.util.Scanner; // Import class Scanner untuk menerima input dari user

public class pertemuan1pbo { //harus samain kaya nama file persis+no spasi
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Menghitung Luas Segitiga
        // Rumus: Luas = 0.5 * alas * tinggi
        System.out.println("=== Menghitung Luas Segitiga ===");
        System.out.print("Masukkan alas segitiga: ");
        double alas = input.nextDouble();
        System.out.print("Masukkan tinggi segitiga: ");
        double tinggi = input.nextDouble();

        double luasSegitiga = 0.5 * alas * tinggi; // rumus luas segitiga
        System.out.println("Luas Segitiga = " + luasSegitiga);

        // Menghitung Luas Persegi Panjang 
        // Rumus: Luas = panjang * lebar
        System.out.println("\n=== Menghitung Luas Persegi Panjang ===");
        System.out.print("Masukkan panjang: ");
        double panjang = input.nextDouble();
        System.out.print("Masukkan lebar: ");
        double lebar = input.nextDouble();

        double luasPersegiPanjang = panjang * lebar; // rumus luas persegi panjang
        System.out.println("Luas Persegi Panjang = " + luasPersegiPanjang);

        // Menghitung Keliling Lingkaran
        // Rumus: Keliling = 2 * phi * jari-jari
        System.out.println("\n=== Menghitung Keliling Lingkaran ===");
        System.out.print("Masukkan jari-jari lingkaran: ");
        double jariJari = input.nextDouble();

        double phi = 3.14; // nilai pendekatan phi, bisa juga pakai Math.PI
        double kelilingLingkaran = 2 * phi * jariJari; // rumus keliling lingkaran
        System.out.println("Keliling Lingkaran = " + kelilingLingkaran);

        input.close(); // menutup scanner setelah selesai digunakan
    }
}