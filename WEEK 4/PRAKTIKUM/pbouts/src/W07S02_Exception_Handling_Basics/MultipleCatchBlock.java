package W07S02_Exception_Handling_Basics;

/**
 * Modul 9 - Kasus 3: Multiple Catch Blocks
 * Menangani spesifik exception (ArrayIndexOutOfBoundsException) sebelum Catch umum Exception.
 */
public class MultipleCatchBlock {
    public static void main(String[] args) {
        System.out.println("=== KASUS 3: MULTIPLE CATCH BLOCKS ===");
        try {
            int[] arr = new int[2];
            arr[5] = 100; // Melanggar batas array
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Catch 1: Indeks array melebihi batas!");
        } catch (Exception e) {
            System.out.println("Catch 2: Exception umum ditangkap.");
        }
    }
}
