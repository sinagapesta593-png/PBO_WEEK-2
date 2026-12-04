package W02S02_Variables_Operators_IO;

/**
 * Modul 2 - Kasus 5: Kasir Diskon Otomatis Minimarket
 * Menggunakan operator perbandingan dan kondisi ternary untuk penentuan diskon.
 */
public class KasirDiskonOtomatis {
    public static void main(String[] args) {
        System.out.println("=== KASUS 5: KASIR DISKON OTOMATIS ===");
        String namaBarang = "Laptop Gaming";
        double hargaSatuan = 12000000.0;
        int kuantitas = 1;

        double totalKotor = hargaSatuan * kuantitas;
        // Diskon 10% jika pembelian melebihi 5.000.000
        double diskon = (totalKotor >= 5000000) ? 0.10 * totalKotor : 0.0;
        double totalBayar = totalKotor - diskon;

        System.out.println("Item           : " + namaBarang);
        System.out.println("Total Kotor    : Rp" + totalKotor);
        System.out.println("Diskon         : Rp" + diskon);
        System.out.println("Total Bayar    : Rp" + totalBayar);
    }
}
