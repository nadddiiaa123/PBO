import java.util.Scanner;

public class soalnilai{
    private double nilaiTugas, nilaiUTS, nilaiUAS;
    private String nama, nim;

    public soalnilai(String nama, String nim, double nilaiTugas, double nilaiUTS, double nilaiUAS){
        this.nama = nama;
        this.nim = nim;
        this.nilaiTugas = nilaiTugas;
        this.nilaiUTS = nilaiUTS;
        this.nilaiUAS = nilaiUAS;
    }
    
    public double getNilaiTugas(){
        return nilaiTugas;
    }
    public double getnilaiUTS(){
        return nilaiUTS;
    }
    public double getNilaiUAS(){
        return nilaiUAS;
    }

    public void tampilkanInfo() {
        System.out.println("=== HASIL PENILAIAN MAHASISWA ===");
        System.out.println("NIM     : ");
        System.out.println("Nama    : ");
        System.out.println("Nilai Tugas    : ");
    }

    public static void hitungNilaiAkhir(double nilaiTugas, double nilaiUTS, double nilaiUAS){
        double hitungNilaiAkhir= (nilaiTugas* 0.3) + (nilaiUTS * 0.3) + (nilaiUAS * 0.4);
    }
    public static void validasiNilai(double nilai){
        if(nilai<0 || nilai> 100){
            System.out.println("Nilai tidak valid");
        }
    }
    public static void tentukanStatus(double hitungNilaiAkhir){
        if(hitungNilaiAkhir >= 60){
            System.out.println("LULUS");
        }else if(hitungNilaiAkhir < 60){
            System.out.println("MAAF ANDA TIDAK LULUS");
        }
    }


    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);




}
}
