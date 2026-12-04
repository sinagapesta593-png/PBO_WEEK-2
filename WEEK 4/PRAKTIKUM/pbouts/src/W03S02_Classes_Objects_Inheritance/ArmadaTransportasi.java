package W03S02_Classes_Objects_Inheritance;

/**
 * Modul 4 - Kasus 3: Armada Transportasi (Multilevel Inheritance)
 * Kendaraan -> KendaraanBermotor -> MobilListrik.
 */
public class ArmadaTransportasi {

    static class Kendaraan {
        protected String jenis;

        public Kendaraan(String jenis) {
            this.jenis = jenis;
        }
    }

    static class KendaraanBermotor extends Kendaraan {
        protected String bahanBakar;

        public KendaraanBermotor(String jenis, String bahanBakar) {
            super(jenis);
            this.bahanBakar = bahanBakar;
        }
    }

    static class MobilListrik extends KendaraanBermotor {
        private int kapasitasBateraiKwh;

        public MobilListrik(String jenis, int kapasitasBateraiKwh) {
            super(jenis, "Listrik");
            this.kapasitasBateraiKwh = kapasitasBateraiKwh;
        }

        public void detailMobil() {
            System.out.println("Jenis: " + jenis + " | Energi: " + bahanBakar + " | Baterai: " + kapasitasBateraiKwh + " kWh");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 3: ARMADA TRANSPORTASI ===");
        MobilListrik tesla = new MobilListrik("Sedan EV", 75);
        tesla.detailMobil();
    }
}
