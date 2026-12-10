import java.util.Scanner;
public class pertemuan3pbo_MenentukanBilanganGanjilAtauGenap{
    public static void main(String[] args){
    Scanner ctk = new Scanner(System.in);
    int bilangan;   
    System.out.println("Menentukan Bilangan ganjil atau genap");
    System.out.print("Masukkan bilangan: ");
    bilangan = ctk.nextInt();

    if(bilangan % 2 == 0){
        System.out.println(bilangan +" adalah genap");
    }
    else if( bilangan == 0){
        System.out.println(bilangan+ " bilangan adalah nol");
    }
    else{
        System.out.println(bilangan +" adalah ganjil");
    }
    ctk.close();
    }
}
