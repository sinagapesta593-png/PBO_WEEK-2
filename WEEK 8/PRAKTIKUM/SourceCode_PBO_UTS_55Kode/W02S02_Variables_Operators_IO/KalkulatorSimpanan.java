package W02S02_Variables_Operators_IO;

/**
 * Modul 2 - Kasus 2: Kalkulator Simpanan & Deposito
 * Menggunakan operator aritmatika dan penugasan untuk estimasi saldo akhir simpanan.
 */
public class KalkulatorSimpanan {
    public static void main(String[] args) {
        System.out.println("=== KASUS 2: KALKULATOR SIMPANAN ===");
        double setoranAwal = 10000000.0;
        double sukuBungaTahunan = 0.06; // 6%
        int tenorTahun = 3;

        // Perhitungan bunga mejemuk sederhana
        double totalBunga = setoranAwal * sukuBungaTahunan * tenorTahun;
        double saldoAkhir = setoranAwal + totalBunga;

        System.out.println("Setoran Awal   : Rp" + setoranAwal);
        System.out.println("Bunga Tahunan  : " + (sukuBungaTahunan * 100) + "%");
        System.out.println("Tenor          : " + tenorTahun + " tahun");
        System.out.println("Total Bunga    : Rp" + totalBunga);
        System.out.println("Saldo Akhir    : Rp" + saldoAkhir);
    }
}
