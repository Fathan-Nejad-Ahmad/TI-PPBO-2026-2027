public class Latihan3BangunDatar {
    public static void main(String[] args) {
        // Latihan 3: array bertipe BangunDatar berisi campuran subclass
        BangunDatar[] daftar = {
            new Lingkaran(7),
            new Persegi(5),
            new Lingkaran(3.5),
            new Persegi(10),
        };

        double totalLuas = 0;
        for (BangunDatar b : daftar) {
            double luas = b.hitungLuas(); // dynamic binding
            System.out.printf("%-10s luas = %.2f%n", b.namaBangun, luas);
            totalLuas += luas;
        }
        System.out.printf("Total luas = %.2f%n", totalLuas);
    }
}
