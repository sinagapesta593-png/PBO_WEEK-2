package W07S02_Exception_Handling_Basics;

/**
 * Modul 9 - Kasus 5: Penggunaan Kata Kunci Throws
 * Mengirimkan checked exception ke method caller untuk ditangani secara tertib.
 */
public class ThrowsDeclarationDemo {

    static void simulasikanAksesFile() throws IllegalAccessException {
        System.out.println("Memeriksa Hak Akses Sistem File...");
        throw new IllegalAccessException("Akses ditolak: Anda bukan Administrator!");
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 5: THROWS DECLARATION ===");
        try {
            simulasikanAksesFile();
        } catch (IllegalAccessException e) {
            System.out.println("Main Handler Menangkap: " + e.getMessage());
        }
    }
}
