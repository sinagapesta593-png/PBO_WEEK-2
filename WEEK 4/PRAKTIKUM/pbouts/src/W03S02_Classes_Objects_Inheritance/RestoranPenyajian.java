package W03S02_Classes_Objects_Inheritance;

/**
 * Modul 4 - Kasus 5: Restoran & Menu Makanan (Hierarchical Inheritance)
 * Parent Class: MenuItem, Subclass: MakananUtama & Minuman.
 */
public class RestoranPenyajian {

    static class MenuItem {
        protected String nama;
        protected double harga;

        public MenuItem(String nama, double harga) {
            this.nama = nama;
            this.harga = harga;
        }
    }

    static class MakananUtama extends MenuItem {
        private boolean isPedas;

        public MakananUtama(String nama, double harga, boolean isPedas) {
            super(nama, harga);
            this.isPedas = isPedas;
        }

        public void infoMakanan() {
            System.out.println("Makanan: " + nama + " | Rp" + harga + " | Pedas: " + isPedas);
        }
    }

    static class Minuman extends MenuItem {
        private String ukuran;

        public Minuman(String nama, double harga, String ukuran) {
            super(nama, harga);
            this.ukuran = ukuran;
        }

        public void infoMinuman() {
            System.out.println("Minuman: " + nama + " | Rp" + harga + " | Size: " + ukuran);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 5: RESTORAN PENYAJIAN ===");
        MakananUtama ayam = new MakananUtama("Ayam Geprek", 20000, true);
        Minuman esTeh = new Minuman("Es Teh Manis", 5000, "Large");

        ayam.infoMakanan();
        esTeh.infoMinuman();
    }
}
