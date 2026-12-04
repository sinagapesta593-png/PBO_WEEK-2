package W07S02_Exception_Handling_Basics;

/**
 * Modul 9 - Kasus 2: Penggunaan Blok Finally
 * Memastikan eksekusi pembersihan resource dalam kondisi error maupun normal.
 */
public class BlockFinallyDemo {
    public static void main(String[] args) {
        System.out.println("=== KASUS 2: BLOK FINALLY ===");
        try {
            System.out.println("Membuka Koneksi File...");
            int data = 50 / 2;
            System.out.println("Proses Data: " + data);
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        } finally {
            System.out.println("Blok Finally: Selalu dieksekusi untuk menutup file.");
        }
    }
}
