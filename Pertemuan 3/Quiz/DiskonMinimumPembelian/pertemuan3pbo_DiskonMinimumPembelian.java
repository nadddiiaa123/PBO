import java.util.Scanner;

public class pertemuan3pbo_DiskonMinimumPembelian {
    public static void main(String[] args){
        Scanner ctk = new Scanner (System.in);
        double pembelian, diskon, potongan, totalBayar;

        System.out.println("Pemberian Diskon dengan jumlah pembelian tertentu ");
        System.out.print("Masukkan total pembelian :");
        pembelian = ctk.nextDouble();
        if(pembelian >= 500000){
            diskon = 20;
        }
        else if (pembelian >= 250000){
            diskon = 10;
        }
        else if (pembelian >= 100000){
            diskon = 5;
        }
        else { //klo <100000, diskonnya 0
            diskon = 0;
        }
        //rumus diskon
        potongan=pembelian*diskon/ 100;
        totalBayar=pembelian-potongan;
     
        System.out.println("Jumlah pembelian : Rp " + pembelian);
        System.out.println("Diskon           : " + diskon + " %");
        System.out.println("Potongan harga   : Rp " + potongan);
        System.out.println("Total bayar      : Rp " + totalBayar);
        ctk.close();  
    }
}
