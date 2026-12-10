package Pertemuan10;

public class Herbivora extends Animal { // dia extends Animal jadi otomatis punya nama umur dan makanan dari induknya

    // atribut khusus Herbivora aja
    public String habitat;
    private int jumlahLambung;
    protected String jenisGigi;

    public Herbivora(String nama, int umur, String habitat, int jumlahLambung) { // constructor ngirim data ke induk lewat super
        super(nama, umur, "Tumbuhan"); // makanan langsung diisi Tumbuhan karena emang udah pasti segitu
        this.habitat = habitat;
        this.jumlahLambung = jumlahLambung;
        this.jenisGigi = "Gigi seri dan geraham lebar"; // jenisGigi juga diisi otomatis ga perlu input
    }

    // tiga method di bawah ini nimpa (override) punya Animal jadi pas dipanggil yang keluar versi herbivora, bukan versi umumnya
    @Override
    public void makan() {
        System.out.println(nama + " sedang mengunyah rumput.");
    }

    @Override
    public void bersuara() {
        System.out.println(nama + " bersuara: Mooo");
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Kategori : Herbivora");  //nampilin kategori dulu terus manggil tampilkanInfo punya induk lewat super
        super.tampilkanInfo();
        System.out.println("Habitat  : " + habitat); //habis itu baru nambahin habitat dan info lambung yang cuma ada di herbivora
        infoLambung();
    }

    @Override
    protected void tampilkanCiri() { // method ini bakal dipanggil dari tampilkanInfo punya Animal, makanya ciri yang keluar jadi ciri gigi herbivora
        System.out.println("Ciri     : " + jenisGigi);
    }

    private void infoLambung() { // private jadi cuma dipake di dalem class ini aja
        System.out.println("Lambung  : " + jumlahLambung + " ruang");
    }
}