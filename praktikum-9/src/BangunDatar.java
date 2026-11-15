public class BangunDatar {
    protected String namaBangun;

    public BangunDatar(String namaBangun) {
        this.namaBangun = namaBangun;
    }

    // Nilai default, akan di-override oleh subclass
    public double hitungLuas() {
        return 0;
    }

    public double hitungKeliling() {
        return 0;
    }

    // TIDAK di-override: otomatis benar untuk setiap subclass (dynamic binding)
    public void tampilkanInfo() {
        System.out.println("Bangun   : " + namaBangun);
        System.out.printf("Luas     : %.2f%n", hitungLuas());
        System.out.printf("Keliling : %.2f%n", hitungKeliling());
    }
}
