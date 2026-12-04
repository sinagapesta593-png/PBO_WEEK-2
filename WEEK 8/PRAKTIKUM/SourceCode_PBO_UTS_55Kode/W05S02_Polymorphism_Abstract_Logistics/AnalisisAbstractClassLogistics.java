package W05S02_Polymorphism_Abstract_Logistics;

/**
 * Modul 7 - Kasus 5: Analisis Abstrak & Polimorfisme Sistem Logistik
 * Menunjukkan penanganan error instansiasi abstrak dan fleksibilitas penambahan armada baru.
 */
public class AnalisisAbstractClassLogistics {

    abstract static class LaporanLogistik {
        public abstract void generateLaporan();
    }

    static class LaporanHarian extends LaporanLogistik {
        @Override
        public void generateLaporan() {
            System.out.println("Generating Laporan Harian Pengiriman... SUCCESS");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 5: ANALISIS LAPORAN LOGISTIK ===");
        // LaporanLogistik l = new LaporanLogistik(); // ERROR: Cannot be instantiated
        LaporanLogistik lap = new LaporanHarian();
        lap.generateLaporan();
    }
}
