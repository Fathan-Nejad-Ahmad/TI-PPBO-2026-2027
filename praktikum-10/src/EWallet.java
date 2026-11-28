public class EWallet extends MetodePembayaran implements BisaCashback {
    public EWallet(String provider) {
        super("E-Wallet " + provider);
    }

    @Override
    public double hitungBiayaAdmin(double jumlah) {
        return 1000;                   // biaya admin tetap
    }

    @Override
    public double hitungCashback(double jumlah) {
        double cashback = jumlah * 5 / 100;   // 5% dari jumlah
        if (cashback > 20000) {
            cashback = 20000;                 // batas maksimal cashback
        }
        return cashback;
    }
}
