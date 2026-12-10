import java.util.Scanner;

public class pertemuan3pbo_PenentuanNamaHariDenganMemberikanSymbo {
    public static void main(String[] args){
        Scanner ctk = new Scanner (System.in);
        int kode;

        System.out.print("Masukkan kode hari (0-6):");
        kode = ctk.nextInt();

        if(kode == 0){
            System.out.println("Kode " + kode + " adalah hari MINGGU");
        } 
        else if(kode == 1){
            System.out.println("Kode " + kode + " adalah hari SENIN");
        } 
        else if(kode == 2){
            System.out.println("Kode " + kode + " adalah hari SELASA");
        } 
        else if(kode == 3){
            System.out.println("Kode " + kode + " adalah hari RABU");
        } 
        else if(kode == 4){
            System.out.println("Kode " + kode + " adalah hari KAMIS");
        } 
        else if(kode == 5){
            System.out.println("Kode " + kode + " adalah hari JUMAT");
        } 
        else if(kode == 6){
            System.out.println("Kode " + kode + " adalah hari SABTU");
        } 
        else{ //klo user input angka diluar angka 0-6
            System.out.println("Kode hari tidak valid");
        }
        ctk.close();
    }
}
