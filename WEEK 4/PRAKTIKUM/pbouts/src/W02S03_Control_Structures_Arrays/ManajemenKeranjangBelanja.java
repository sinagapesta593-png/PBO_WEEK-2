package W02S03_Control_Structures_Arrays;

/**
 * Modul 3 - Kasus 4: Manajemen Keranjang Belanja
 * Menggunakan Array untuk simulasi penambahan, pencarian, dan iterasi item belanja.
 */
public class ManajemenKeranjangBelanja {
    public static void main(String[] args) {
        System.out.println("=== KASUS 4: KERANJANG BELANJA ===");
        String[] keranjang = new String[5];
        
        // Menambah item
        keranjang[0] = "Minyak Goreng";
        keranjang[1] = "Beras 5kg";
        keranjang[2] = "Gula Pasir";

        System.out.println("Daftar Belanja Saat Ini:");
        for (int i = 0; i < keranjang.length; i++) {
            if (keranjang[i] != null) {
                System.out.println((i + 1) + ". " + keranjang[i]);
            }
        }

        // Pencarian item
        String cari = "Beras 5kg";
        boolean ketemu = false;
        for (int i = 0; i < keranjang.length; i++) {
            if (cari.equals(keranjang[i])) {
                System.out.println("Item \"" + cari + "\" ditemukan pada posisi index " + i);
                ketemu = true;
                break;
            }
        }
        if (!ketemu) System.out.println("Item tidak ditemukan.");
    }
}
