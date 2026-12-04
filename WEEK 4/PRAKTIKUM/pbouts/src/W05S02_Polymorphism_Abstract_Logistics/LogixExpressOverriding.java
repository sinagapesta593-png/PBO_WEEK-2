package W05S02_Polymorphism_Abstract_Logistics;

/**
 * Modul 7 - Kasus 2: LOGIX Express - Kurir Pengiriman (Method Overriding)
 * Runtime polymorphism antara KurirReguler dan KurirDrone.
 */
public class LogixExpressOverriding {

    static class KurirReguler {
        protected String nama;

        public KurirReguler(String nama) {
            this.nama = nama;
        }

        public void kirimBarang(String alamat) {
            System.out.println(nama + " mengantar paket ke " + alamat + " via jalur darat.");
        }
    }

    static class KurirDrone extends KurirReguler {
        private String idDrone;

        public KurirDrone(String nama, String idDrone) {
            super(nama);
            this.idDrone = idDrone;
        }

        @Override
        public void kirimBarang(String alamat) {
            System.out.println("Drone [" + idDrone + "] Operator " + nama + " terbang melintasi udara ke " + alamat);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 2: LOGIX OVERRIDING KURIR ===");
        KurirReguler k1 = new KurirReguler("Budi");
        KurirReguler k2 = new KurirDrone("Arka", "DRN-01");

        k1.kirimBarang("Jl. Sudirman No. 10");
        k2.kirimBarang("Gedung Graha Lt. 5"); // Dipanggil lewat referensi Parent tapi eksekusi Child
    }
}
