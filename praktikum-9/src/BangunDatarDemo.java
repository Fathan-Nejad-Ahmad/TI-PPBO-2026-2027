public class BangunDatarDemo {
    public static void main(String[] args) {
        BangunDatar[] daftar = {
            new Lingkaran(7),
            new Persegi(5),
            new PersegiPanjang(8, 6),
            new Lingkaran(3),
            new PersegiPanjang(12, 4),
            new Persegi(9),
        };

        double totalLuas = 0;
        BangunDatar terbesar = daftar[0];

        for (BangunDatar b : daftar) {
            b.tampilkanInfo();   // satu panggilan, hasil sesuai jenis bangun
            System.out.println("------------------------");
            totalLuas += b.hitungLuas();
            if (b.hitungLuas() > terbesar.hitungLuas()) {
                terbesar = b;
            }
        }

        System.out.printf("Total luas seluruh bangun : %.2f%n", totalLuas);
        System.out.printf("Luas terbesar             : %s (%.2f)%n",
                terbesar.namaBangun, terbesar.hitungLuas());
    }
}
