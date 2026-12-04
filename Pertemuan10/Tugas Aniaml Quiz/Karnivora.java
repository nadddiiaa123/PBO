package Pertemuan10;

public class Karnivora extends Animal {

    // atribut khusus punya Karnivora aja
    public String habitat;
    private int kecepatanLari;
    protected String jenisGigi;

    public Karnivora(String nama, int umur, String habitat, int kecepatanLari) {
        super(nama, umur, "Daging"); //data dikirim ke induk lewat super
        this.habitat = habitat;
        this.kecepatanLari = kecepatanLari;
        this.jenisGigi = "Gigi taring tajam"; //makanan langsung diisi Daging dan jenisGigi diisi otomatis
    }

    @Override
    public void makan() {
        System.out.println(nama + " sedang merobek daging.");
    }

    @Override
    public void bersuara() {
        System.out.println(nama + " bersuara: Roaarr!");
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Kategori : Karnivora"); //tampilin kategori dulu lalu info umum dari induk lewat super, terakhir baru habitat dan info berburu yang khas karnivora
        super.tampilkanInfo();
        System.out.println("Habitat  : " + habitat);
        berburu();
    }

    @Override
    protected void tampilkanCiri() {  //dipanggil otomatis dari tampilkanInfo punya Animal
        System.out.println("Ciri     : " + jenisGigi);
    }

    private void berburu() { // private jadi cuma kepake di dalem class ini
        System.out.println("Berburu  : Lari hingga " + kecepatanLari + " km/jam");
    }
}