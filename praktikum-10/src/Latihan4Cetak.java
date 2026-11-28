public class Latihan4Cetak {
    public static void main(String[] args) {
        Cetak[] daftar = {
            new Laporan("Laporan Praktikum 10"),
            new Struk("TRX-001", 150000),
            new Laporan("Laporan Keuangan"),
            new Struk("TRX-002", 75000),
        };

        for (Cetak c : daftar) {
            c.cetak();
        }
    }
}
