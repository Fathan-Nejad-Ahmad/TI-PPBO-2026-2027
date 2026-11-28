import java.util.Scanner;

public class TokoPembayaran {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nominal belanja (Rp): ");
        double jumlah = sc.nextDouble();
        System.out.println();

        MetodePembayaran[] daftar = {
            new Tunai(),
            new KartuKredit("BCA"),
            new EWallet("GoPay"),
            new EWallet("OVO"),
        };

        MetodePembayaran terbaik = null;
        double totalBersihTerkecil = Double.MAX_VALUE;

        for (MetodePembayaran m : daftar) {
            m.prosesPembayaran(jumlah);

            double cashback = 0;
            if (m instanceof BisaCashback) {
                cashback = ((BisaCashback) m).hitungCashback(jumlah);
                System.out.println("Cashback     : " + cashback);
            }

            double totalBersih = jumlah + m.hitungBiayaAdmin(jumlah) - cashback;
            System.out.println("Total bersih : " + totalBersih);
            System.out.println("------------------------------");

            if (totalBersih < totalBersihTerkecil) {
                totalBersihTerkecil = totalBersih;
                terbaik = m;
            }
        }

        System.out.println("Metode paling hemat : " + terbaik.namaMetode);
        System.out.println("Total bersih        : " + totalBersihTerkecil);
    }
}
