public class Struk implements Cetak {
    private String nomor;
    private double total;

    public Struk(String nomor, double total) {
        this.nomor = nomor;
        this.total = total;
    }

    @Override
    public void cetak() {
        System.out.println("Mencetak struk " + nomor + " dengan total Rp" + total);
    }
}
