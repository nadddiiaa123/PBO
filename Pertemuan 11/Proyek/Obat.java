public class Obat {
    private String nama;
    private int harga, stok;

    // Constructor
    public Obat(String n, int h, int s) {
        nama = n;
        harga = h;
        stok = s;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    // Method untuk polymorphism, akan di-override oleh subclass
    public void tampilInfo() {
        System.out.println("Nama     : " + nama);
        System.out.println("Harga    : Rp" + harga);
        System.out.println("Stok     : " + stok);
    }

    // Setter
    public void setHarga(int h) {
        harga = h;
    }

    public void setStok(int s) {
        if (s < 0) { // stok tidak boleh negatif
            throw new IllegalArgumentException("Stok tidak boleh negatif!");
        }
        stok = s;
    }
}