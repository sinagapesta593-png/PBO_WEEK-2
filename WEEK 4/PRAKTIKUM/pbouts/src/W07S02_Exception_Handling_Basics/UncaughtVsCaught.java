package W07S02_Exception_Handling_Basics;

/**
 * Modul 9 - Kasus 1: Uncaught Exception vs Handling Exception
 * Penanganan ArithmeticException akibat pembagian dengan nol.
 */
public class UncaughtVsCaught {
    public static void main(String[] args) {
        System.out.println("=== KASUS 1: HANDLING ARITHMETIC EXCEPTION ===");
        try {
            int hasil = 10 / 0; // Berpotensi crash jika uncaught
            System.out.println("Hasil: " + hasil);
        } catch (ArithmeticException ex) {
            System.out.println("Error Ditangkap: Pembagian dengan nol tidak diperbolehkan!");
            System.out.println("Pesan Error: " + ex.getMessage());
        }
    }
}
