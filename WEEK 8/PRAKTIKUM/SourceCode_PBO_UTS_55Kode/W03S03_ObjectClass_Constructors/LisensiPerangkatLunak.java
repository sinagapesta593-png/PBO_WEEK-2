package W03S03_ObjectClass_Constructors;

/**
 * Modul 5 - Kasus 4: Lisensi Perangkat Lunak
 * Implementasi Getter dan Setter dengan validasi data internal.
 */
public class LisensiPerangkatLunak {

    static class SoftwareLicense {
        private String productKey;
        private int masaAktifHari;

        public String getProductKey() {
            return productKey;
        }

        public void setProductKey(String productKey) {
            this.productKey = productKey;
        }

        public int getMasaAktifHari() {
            return masaAktifHari;
        }

        public void setMasaAktifHari(int masaAktifHari) {
            if (masaAktifHari < 0) {
                System.out.println("Error: Masa aktif tidak boleh negatif!");
            } else {
                this.masaAktifHari = masaAktifHari;
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 4: LISENSI PERANGKAT LUNAK ===");
        SoftwareLicense lisensi = new SoftwareLicense();
        lisensi.setProductKey("WIN-10-PRO-2026");
        lisensi.setMasaAktifHari(365);

        System.out.println("Key Lisensi : " + lisensi.getProductKey());
        System.out.println("Masa Aktif  : " + lisensi.getMasaAktifHari() + " hari");

        // Uji coba setting nilai validasi salah
        lisensi.setMasaAktifHari(-30);
    }
}
