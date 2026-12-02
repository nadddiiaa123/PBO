import java.util.Scanner;

public class pertemuan2pbo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("==Menghitung Luas Kerucut==");
        System.out.print("Masukkan Jari-jari: ");
        double jarijari= input.nextDouble();
        System.out.print("Masukkan sisi: ");
        double sisi= input.nextDouble();

        double luasKerucut= Math.PI *jarijari*(jarijari+sisi);
        
        System.out.println("Luas Kerucut: "+ Math.round(luasKerucut));
        input.close();
    }
}