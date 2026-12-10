public class Antibiotik extends ObatResep {
    private int lamaHari;

    public Antibiotik(String n, int h, int s, int d, int l) {
        super(n, h, s, d);
        lamaHari = l;
    }

    public int getLamaHari() {
        return lamaHari;
    }

    // Override: menambah info lama konsumsi
    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Lama     : " + lamaHari + " hari");
    }
}