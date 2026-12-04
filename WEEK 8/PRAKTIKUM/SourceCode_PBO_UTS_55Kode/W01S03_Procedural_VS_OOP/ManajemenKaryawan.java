package W01S03_Procedural_VS_OOP;

/**
 * Modul 1 - Kasus 2: Manajemen Karyawan
 * Komparasi Prosedural vs OOP pada pengolahan gaji karyawan.
 */
public class ManajemenKaryawan {

    // --- Prosedural ---
    public static double hitungGajiProsedural(double gajiPokok, double tunjangan) {
        return gajiPokok + tunjangan;
    }

    // --- OOP ---
    static class Karyawan {
        private String nama;
        private double gajiPokok;
        private double tunjangan;

        public Karyawan(String nama, double gajiPokok, double tunjangan) {
            this.nama = nama;
            this.gajiPokok = gajiPokok;
            this.tunjangan = tunjangan;
        }

        public double hitungTotalGaji() {
            return gajiPokok + tunjangan;
        }

        public void cetakSlipGaji() {
            System.out.println("Karyawan: " + nama + " | Total Gaji: Rp" + hitungTotalGaji());
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 2: MANAJEMEN KARYAWAN ===");
        // Prosedural
        System.out.println("[Prosedural] Total Gaji: Rp" + hitungGajiProsedural(4000000, 1000000));

        // OOP
        Karyawan k = new Karyawan("Budi", 4000000, 1000000);
        k.cetakSlipGaji();
    }
}
