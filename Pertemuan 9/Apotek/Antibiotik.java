public class Antibiotik extends ObatResep {
    private int lamaHari;

    public Antibiotik(String n, int h, int s, int d, int l) {
        super(n, h, s, d);
        lamaHari = l;
    }

    public int getLamaHari() {
        return lamaHari;
    }
}