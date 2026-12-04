package W01S03_Procedural_VS_OOP;

/**
 * Modul 1 - Kasus 5: Rumah Sakit
 * Komparasi Prosedural vs OOP pada kalkulasi tagihan menginap pasien.
 */
public class RumahSakit {

    // --- Prosedural ---
    public static double hitungTagihanRawatProsedural(int lamaInap, double tarifKamar) {
        return lamaInap * tarifKamar;
    }

    // --- OOP ---
    static class Pasien {
        private String namaPasien;
        private String kelasKamar;
        private double tarifPerMalam;

        public Pasien(String namaPasien, String kelasKamar, double tarifPerMalam) {
            this.namaPasien = namaPasien;
            this.kelasKamar = kelasKamar;
            this.tarifPerMalam = tarifPerMalam;
        }

        public double hitungTotalTagihan(int hari) {
            return hari * tarifPerMalam;
        }

        public void tampilkanTagihan(int hari) {
            System.out.println("Pasien: " + namaPasien + " (" + kelasKamar + ") | Rawat " + hari + " Hari: Rp" + hitungTotalTagihan(hari));
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 5: RUMAH SAKIT ===");
        // Prosedural
        System.out.println("[Prosedural] Tagihan Inap: Rp" + hitungTagihanRawatProsedural(4, 500000));

        // OOP
        Pasien p = new Pasien("Siti", "VIP", 500000);
        p.tampilkanTagihan(4);
    }
}
