// Rantai inheritance 3 tingkat: Pegawai -> Manager -> Direktur
public class Direktur extends Manager {
    private double tunjanganSaham;

    public Direktur(String nama, String nip, double gajiPokok,
                    double tunjanganJabatan, double tunjanganSaham) {
        super(nama, nip, gajiPokok, tunjanganJabatan);
        this.tunjanganSaham = tunjanganSaham;
    }

    public double getTunjanganSaham() {
        return tunjanganSaham;
    }

    // Latihan 4: pakai hasil Manager lalu tambahkan tunjanganSaham
    @Override
    public double hitungGaji() {
        return super.hitungGaji() + tunjanganSaham;
    }
}
