package Pertemuan10;

// Superclass yg isinya data dan kelakuan umum yang nanti diwarisin sama class anak kaya Herbivora dan Karnivora
public class Animal {

    public String nama; //nama dibuat public jadi bisa diakses dari mana aja
    private int umur; //umur private jadi cuma bisa diubah lewat getter dan setter biar aman
    protected String makanan; //makanan protected jadi class anak bisa langsung pake

    public Animal(String nama, int umur, String makanan) { //constructor ini dipanggil tiap bikin hewan baru
        this.nama = nama;
        setUmur(umur); //umur sengaja lewat setUmur biar langsung kena pengecekan negatif
        this.makanan = makanan;
    }

    public int getUmur() { //getter buat ngambil nilai umur dari luar class
        return umur;
    }

    public void setUmur(int umur) { //setter cuma nerima umur kalo ga negatif
        if (umur >= 0) {
            this.umur = umur;
        } else { //kalo negatif umurnya ga berubah dan muncul pesan peringatan
            System.out.println("Umur tidak boleh negatif!");
        }
    }

    // makan dan bersuara ini versi umum aja, nanti di class anak di override biar tiap jenis hewan hasilnya beda
    public void makan() {
        System.out.println(nama + " sedang makan."); 
    }

    public void bersuara() {
        System.out.println(nama + " mengeluarkan suara.");
    }

    // method ini nampilin semua info hewan namun, karena tampilkanCiri di override anak yang jalan nanti versi punya anaknya
    public void tampilkanInfo() {
        System.out.println("Nama     : " + nama);
        System.out.println("Umur     : " + umur + " tahun");
        System.out.println("Makanan  : " + makanan);
        tampilkanCiri();
        bernapas();
    }

    protected void tampilkanCiri() {  //protected jadi boleh di override sama class anak
        System.out.println("Ciri     : Hewan pada umumnya");
    }

    private void bernapas() { // private jadi cuma bisa dipanggil dari dalem Animal sendiri, anak ga bisa manggil langsung tapi tetep ikut jalan lewat tampilkanInfo
        System.out.println("Napas    : " + nama + " sedang bernapas.");
    }
}