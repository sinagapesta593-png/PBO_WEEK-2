package W07S02_Exception_Handling_Basics;

/**
 * Modul 9 - Kasus 4: Melempar Kembali Exception (Re-throwing Exception)
 * Menggunakan kata kunci throw untuk meneruskan exception ke pemanggil luar.
 */
public class ThrowAndRethrow {

    static void validasiUmur(int umur) {
        try {
            if (umur < 17) {
                throw new IllegalArgumentException("Umur belum mencukupi (Minimal 17)!");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("[Inner Catch] Mencatat log kesalahan...");
            throw e; // Melempar kembali exception
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 4: THROW & RETHROW ===");
        try {
            validasiUmur(15);
        } catch (IllegalArgumentException e) {
            System.out.println("[Main Catch] Menangkap re-thrown exception: " + e.getMessage());
        }
    }
}
