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

    // Setter
    public void setHarga(int h) {
        harga = h;
    }

    public void setStok(int s) {
        stok = s;
    }
}