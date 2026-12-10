package Pertemuan10;

public class Insektivora extends Animal {

    // atribut khusus punya Insektivora aja
    public String habitat;
    private int panjangLidah;
    protected String alatMakan;

    public Insektivora(String nama, int umur, String habitat, int panjangLidah) {
        super(nama, umur, "Serangga");  // makanan otomatis Serangga dan alatMakan juga diisi sendiri isisanya dikirim ke induk lewat super
        this.habitat = habitat;
        this.panjangLidah = panjangLidah;
        this.alatMakan = "Lidah panjang dan lengket";
    }

    @Override
    public void makan() {
        System.out.println(nama + " sedang menjilat semut.");
    }

    @Override
    public void bersuara() {
        System.out.println(nama + " bersuara: Sss... sss...");
    }

    @Override
    public void tampilkanInfo() { // kategori dulu lalu info umum dari induk lewat super terakhir habitat dan info panjang lidah
        System.out.println("Kategori : Insektivora");
        super.tampilkanInfo();
        System.out.println("Habitat  : " + habitat);
        infoLidah();
    }

    @Override
    protected void tampilkanCiri() { //dipanggil otomatis dari tampilkanInfo punya Animal
        System.out.println("Ciri     : " + alatMakan); // ciri yang tampil disini itu alat makannya bukan gigi
    
    }

    private void infoLidah() {// private jadi cuma kepake di dalem class ini
        System.out.println("Lidah    : " + panjangLidah + " cm");
    }
}