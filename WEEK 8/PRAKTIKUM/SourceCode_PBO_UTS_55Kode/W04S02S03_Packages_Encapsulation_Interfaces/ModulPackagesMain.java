package W04S02S03_Packages_Encapsulation_Interfaces;

/**
 * Modul 6 - Kasus 1: Manajemen Package & Enkapsulasi Pembayaran
 * Menyimpan dataSensitif secara private dan mengontrol akses lewat method public.
 */
public class ModulPackagesMain {

    static class Transaksi {
        private String idTransaksi;
        private double jumlah;

        public Transaksi(String idTransaksi, double jumlah) {
            this.idTransaksi = idTransaksi;
            this.jumlah = jumlah;
        }

        public String getIdTransaksi() {
            return idTransaksi;
        }

        public double getJumlah() {
            return jumlah;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 1: PACKAGE & ENKAPSULASI ===");
        Transaksi t = new Transaksi("TRX-99812", 250000.0);
        System.out.println("ID Transaksi : " + t.getIdTransaksi());
        System.out.println("Total Bayar  : Rp" + t.getJumlah());
    }
}
