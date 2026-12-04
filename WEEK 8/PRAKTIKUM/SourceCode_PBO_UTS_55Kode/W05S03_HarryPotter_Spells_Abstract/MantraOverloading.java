package W05S03_HarryPotter_Spells_Abstract;

/**
 * Modul 8 - Kasus 1: Mantra Sihir (Method Overloading)
 * Variasi pemanggilan ucapkan() dengan parameter nama, kekuatan, dan target.
 */
public class MantraOverloading {

    static class Mantra {
        public void ucapkan(String namaMantra) {
            System.out.println("Mengucapkan mantra: " + namaMantra);
        }

        public void ucapkan(String namaMantra, int kekuatan) {
            System.out.println("Mengucapkan mantra: " + namaMantra + " dengan kekuatan " + kekuatan);
        }

        public void ucapkan(String namaMantra, int kekuatan, String target) {
            System.out.println("Mengucapkan mantra: " + namaMantra + " kekuatan " + kekuatan + " pada " + target);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 1: MANTRA OVERLOADING ===");
        Mantra m = new Mantra();
        m.ucapkan("Expelliarmus");
        m.ucapkan("Expelliarmus", 8);
        m.ucapkan("Expelliarmus", 15, "Voldemort");
    }
}
