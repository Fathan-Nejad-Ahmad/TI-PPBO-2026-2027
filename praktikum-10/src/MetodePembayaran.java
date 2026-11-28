public abstract class MetodePembayaran {
    protected String namaMetode;

    public MetodePembayaran(String namaMetode) {
        this.namaMetode = namaMetode;
    }

    // wajib diisi subclass
    public abstract double hitungBiayaAdmin(double jumlah);

    // method biasa, memakai hasil hitungBiayaAdmin() milik subclass
    public void prosesPembayaran(double jumlah) {
        double admin = hitungBiayaAdmin(jumlah);
        System.out.println("Metode       : " + namaMetode);
        System.out.println("Belanja      : " + jumlah);
        System.out.println("Biaya admin  : " + admin);
        System.out.println("Total bayar  : " + (jumlah + admin));
    }
}
