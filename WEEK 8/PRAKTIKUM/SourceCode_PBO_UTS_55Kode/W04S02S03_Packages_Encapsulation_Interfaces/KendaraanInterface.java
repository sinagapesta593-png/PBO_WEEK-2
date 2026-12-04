package W04S02S03_Packages_Encapsulation_Interfaces;

/**
 * Modul 6 - Kasus 2: System Kendaraan (Interface IKendaraan)
 * Implementasi interface lengkap pada Motor dan Mobil.
 */
public class KendaraanInterface {

    interface IKendaraan {
        void setWarna(String warna);
        String getWarna();
        void cetakSpesifikasi();
    }

    static class SepedaMotor implements IKendaraan {
        private String warna;
        private int cc;

        public SepedaMotor(int cc) {
            this.cc = cc;
        }

        @Override
        public void setWarna(String warna) {
            this.warna = warna;
        }

        @Override
        public String getWarna() {
            return warna;
        }

        @Override
        public void cetakSpesifikasi() {
            System.out.println("Sepeda Motor warna " + warna + " | Kapasitas Mesin: " + cc + " cc");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 2: INTERFACE KENDARAAN ===");
        IKendaraan motor = new SepedaMotor(150);
        motor.setWarna("Merah");
        motor.cetakSpesifikasi();
    }
}
