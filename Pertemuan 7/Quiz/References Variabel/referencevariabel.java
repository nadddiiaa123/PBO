public class referencevariabel {

    private static void printAll(Double d1, Double d2, Double d3) {// d1, d2, d3 = parameter referensi, nunjuk ke objek yang sama dengan di main
        System.out.println(d1.toString());// method toString ditumpuk di atas printAll, lalu dibuang
        System.out.println(d2.toString());
        System.out.println(d3.toString());
    }

    public static void main(String args[]) {
        Double dbl1, dbl2, dbl3;// variabel referensi di call method main, belum nunjuk ke apa-apa
        dbl1 = new Double(4.5);// objek Double dibuat di heap alamatnya disimpan di dbl1 begitupun selanjutnya sampai dbl3
        dbl2 = new Double(7.25);                                     
        dbl3 = new Double(10.0);                                     

        printAll(dbl1, dbl2, dbl3);// yang dikirim cuma alamat objek di heap, objeknya sendiri nggak digandakan
    }
}
