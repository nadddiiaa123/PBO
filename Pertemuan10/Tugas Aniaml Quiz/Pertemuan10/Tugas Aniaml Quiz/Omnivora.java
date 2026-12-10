package Pertemuan10;

public class Omnivora extends Animal { //turunan dari Animal

    // kumpulan atribut khusus punya Omnivora aja
    public String habitat;
    private String makananFavorit;
    protected String jenisGigi;

    public Omnivora(String nama, int umur, String habitat, String makananFavorit) {
        super(nama, umur, "Tumbuhan dan daging");  // makanan utama tetap diisi otomatis lewat super
        this.habitat = habitat;
        this.makananFavorit = makananFavorit;
        this.jenisGigi = "Gigi taring dan geraham";
    }

    @Override
    public void makan() {
        System.out.println(nama + " sedang makan buah dan ikan.");
    }

    @Override
    public void bersuara() {
        System.out.println(nama + " bersuara: Grrr!");
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Kategori : Omnivora"); //urutannya kategori dulu terus info dari induk lewat super , habis itu habitat dan makanan favorit
        super.tampilkanInfo();
        System.out.println("Habitat  : " + habitat);
        infoFavorit();
    }

    @Override
    protected void tampilkanCiri() { //ikut kepanggil dari tampilkanInfo punya Animal
        System.out.println("Ciri     : " + jenisGigi);
    }

    private void infoFavorit() {  //private jadi cuma dipake di dalem class ini
        System.out.println("Favorit  : " + makananFavorit);
    }
}