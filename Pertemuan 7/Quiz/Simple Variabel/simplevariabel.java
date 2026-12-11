public class simplevariabel {

    public static double luasSegitiga(double alas, double tinggi) { // alas + tinggi itu parameternya
        double temp; // variabel lokal, ada di call method luasSegitiga
        temp = 0.5 * alas * tinggi; // rumus luas segitiga = 1/2 x alas x tinggi
        return temp; // hasilnya dikirim lagi ke main, trus method luasSegitiga dibuang
    }

    public static void main(String args[]) {
        double a = 8; // pendeklarasian alas segitiga
        double t = 5; // untuk mendeklarasikan tinggi segitiga
        double luas; // belum ada isinya, nunggu hasil dari luasSegitiga
        luas = luasSegitiga(a, t); // manggil luasSegitiga, nilai a & t dicopy ke parameter
        System.out.println("Luas segitiga dengan alas " + a + " dan tinggi " + t + " adalah " + luas); //untuk mencetak hasilnya
    }
}
