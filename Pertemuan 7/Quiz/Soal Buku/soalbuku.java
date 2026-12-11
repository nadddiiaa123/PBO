import java.util.Scanner;

public class soalbuku{ 
    String judul;
    String penulis;
    int tahunTerbit;


 public soalbuku(String judul, String penulis, int tahunTerbit){
    this.judul = judul;
    this.penulis = penulis;
    this.tahunTerbit = tahunTerbit;
}

public void tampilkanInfo() {
    System.out.println(" == DATA BUKU ==");
    System.out.println(" Judul            : "+ judul );
    System.out.println(" Penulis          : "+ penulis);
    System.out.println(" Tahun terbit     : "+ tahunTerbit);
}

 public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    
    soalbuku buku1 = new soalbuku("Bahasa Pemrograman",  "Ranny",  2007);
    soalbuku buku2 = new soalbuku("Belajar Java", "Rahmat", 20016);
    

    buku1.tampilkanInfo();
    buku2.tampilkanInfo();

}
}
