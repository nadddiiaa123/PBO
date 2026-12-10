public class ObatResep extends Obat {
    private int dosisMg;

    public ObatResep(String n, int h, int s, int d) {
        super(n, h, s);
        dosisMg = d;
    }

    public int getDosisMg() {
        return dosisMg;
    }

    // Override, menambah info dosis
    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Dosis    : " + dosisMg + " mg");
    }
}