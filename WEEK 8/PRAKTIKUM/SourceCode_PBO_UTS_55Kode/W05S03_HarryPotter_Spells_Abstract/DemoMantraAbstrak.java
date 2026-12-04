package W05S03_HarryPotter_Spells_Abstract;

/**
 * Modul 8 - Kasus 3: Abstract Class MantraAbstrak
 * Subclass Expelliarmus dan ExpectoPatronum implementasi efek().
 */
public class DemoMantraAbstrak {

    abstract static class MantraAbstrak {
        private String nama;

        public MantraAbstrak(String nama) {
            this.nama = nama;
        }

        public abstract void efek();

        public void ucapkan() {
            System.out.println("Mengucapkan mantra: " + nama);
        }
    }

    static class ExpectoPatronum extends MantraAbstrak {
        public ExpectoPatronum() { super("Expecto Patronum"); }

        @Override
        public void efek() {
            System.out.println("Efek: Memanggil Patronus perak untuk mengusir Dementor!");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 3: DEMO MANTRA ABSTRAK ===");
        MantraAbstrak m = new ExpectoPatronum();
        m.ucapkan();
        m.efek();
    }
}
