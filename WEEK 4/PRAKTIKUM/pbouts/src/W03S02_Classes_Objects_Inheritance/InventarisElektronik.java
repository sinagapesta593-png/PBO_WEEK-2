package W03S02_Classes_Objects_Inheritance;

/**
 * Modul 4 - Kasus 2: Inventaris Toko Elektronik (Single Inheritance)
 * Parent Class: PerangkatElektronik, Subclass: Laptop.
 */
public class InventarisElektronik {

    static class PerangkatElektronik {
        protected String merk;
        protected double dayaWatt;

        public PerangkatElektronik(String merk, double dayaWatt) {
            this.merk = merk;
            this.dayaWatt = dayaWatt;
        }

        public void infoPerangkat() {
            System.out.println("Merk: " + merk + " | Daya: " + dayaWatt + " W");
        }
    }

    static class Laptop extends PerangkatElektronik {
        private int ukuranRamGb;

        public Laptop(String merk, double dayaWatt, int ukuranRamGb) {
            super(merk, dayaWatt);
            this.ukuranRamGb = ukuranRamGb;
        }

        public void infoLaptop() {
            infoPerangkat();
            System.out.println("RAM: " + ukuranRamGb + " GB");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 2: INVENTARIS ELEKTRONIK ===");
        Laptop myLaptop = new Laptop("ASUS ROG", 180, 32);
        myLaptop.infoLaptop();
    }
}
