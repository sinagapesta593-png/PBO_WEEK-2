package W05S03_HarryPotter_Spells_Abstract;

/**
 * Modul 8 - Kasus 2: Hierarki Penyihir Hogwarts (Method Overriding)
 * Overriding ucapkanMantra() pada HarryPotter, Hermione, dan RonWeasley.
 */
public class DemoPenyihirOverriding {

    static class Penyihir {
        public void ucapkanMantra() {
            System.out.println("Mengucapkan mantra standar.");
        }
    }

    static class HarryPotter extends Penyihir {
        @Override
        public void ucapkanMantra() {
            System.out.println("Harry Potter mengucapkan mantra dengan tongkat kayu hezel.");
        }
    }

    static class Hermione extends Penyihir {
        @Override
        public void ucapkanMantra() {
            System.out.println("Hermione mengucapkan mantra dengan artikulasi sangat tepat.");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 2: DEMO PENYIHIR OVERRIDING ===");
        Penyihir p1 = new HarryPotter();
        Penyihir p2 = new Hermione();

        p1.ucapkanMantra();
        p2.ucapkanMantra();
    }
}
