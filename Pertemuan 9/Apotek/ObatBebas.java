public class ObatBebas extends Obat {
    private String kegunaan;

    public ObatBebas(String n, int h, int s, String k) {
        super(n, h, s);
        kegunaan = k;
    }

    public String getKegunaan() {
        return kegunaan;
    }
}