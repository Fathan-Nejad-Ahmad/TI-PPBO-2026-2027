public class KartuKredit extends MetodePembayaran implements BisaCashback {
    public KartuKredit(String bank) {
        super("Kartu Kredit " + bank);
    }

    @Override
    public double hitungBiayaAdmin(double jumlah) {
        return jumlah * 2 / 100;       // 2% dari jumlah
    }

    @Override
    public double hitungCashback(double jumlah) {
        return jumlah * 1 / 100;       // 1% dari jumlah
    }
}
