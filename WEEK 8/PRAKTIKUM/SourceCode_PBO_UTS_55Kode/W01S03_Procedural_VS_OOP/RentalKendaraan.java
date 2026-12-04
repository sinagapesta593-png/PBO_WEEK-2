package W01S03_Procedural_VS_OOP;

/**
 * Modul 1 - Kasus 3: Rental Kendaraan
 * Komparasi Prosedural vs OOP pada perhitungan biaya sewa kendaraan.
 */
public class RentalKendaraan {

    // --- Prosedural ---
    public static double hitungBiayaSewaProsedural(int hari, double tarifPerHari) {
        return hari * tarifPerHari;
    }

    // --- OOP ---
    static class MobilSewa {
        private String tipeMobil;
        private double tarifPerHari;

        public MobilSewa(String tipeMobil, double tarifPerHari) {
            this.tipeMobil = tipeMobil;
            this.tarifPerHari = tarifPerHari;
        }

        public double hitungTotalSewa(int hari) {
            return hari * tarifPerHari;
        }

        public void detailSewa(int hari) {
            System.out.println("Mobil: " + tipeMobil + " | Sewa " + hari + " hari: Rp" + hitungTotalSewa(hari));
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 3: RENTAL KENDARAAN ===");
        // Prosedural
        System.out.println("[Prosedural] Biaya Sewa: Rp" + hitungBiayaSewaProsedural(3, 350000));

        // OOP
        MobilSewa avanza = new MobilSewa("Toyota Avanza", 350000);
        avanza.detailSewa(3);
    }
}
