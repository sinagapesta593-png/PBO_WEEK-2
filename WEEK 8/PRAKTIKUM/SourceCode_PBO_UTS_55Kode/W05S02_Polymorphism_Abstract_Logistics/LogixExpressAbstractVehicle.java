package W05S02_Polymorphism_Abstract_Logistics;

/**
 * Modul 7 - Kasus 3: LOGIX Express - Abstract Class KendaraanEkspedisi
 * Memaksa subclass TrukBox dan MobilVan mengimplementasikan method abstrak angkutBarang().
 */
public class LogixExpressAbstractVehicle {

    abstract static class KendaraanEkspedisi {
        protected String noPolisi;
        protected int kapasitasKg;

        public KendaraanEkspedisi(String noPolisi, int kapasitasKg) {
            this.noPolisi = noPolisi;
            this.kapasitasKg = kapasitasKg;
        }

        public void infoKendaraan() {
            System.out.println("Plat: " + noPolisi + " | Kapasitas: " + kapasitasKg + " Kg");
        }

        public abstract void angkutBarang(String namaBarang);
    }

    static class TrukBox extends KendaraanEkspedisi {
        public TrukBox(String noPolisi, int kapasitasKg) {
            super(noPolisi, kapasitasKg);
        }

        @Override
        public void angkutBarang(String namaBarang) {
            System.out.println("Truk Box [" + noPolisi + "] memuat " + namaBarang + " ke kontainer pendingin.");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 3: LOGIX ABSTRACT KENDARAAN ===");
        TrukBox fuso = new TrukBox("B 9081 TXT", 5000);
        fuso.infoKendaraan();
        fuso.angkutBarang("20 Unit Kulkas");
    }
}
