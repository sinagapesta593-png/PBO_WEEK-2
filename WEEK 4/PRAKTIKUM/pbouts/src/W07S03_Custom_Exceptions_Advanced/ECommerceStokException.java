package W07S03_Custom_Exceptions_Advanced;

/**
 * Modul 10 - Kasus 3: Custom Exception StokHabisException
 * Penanganan order e-commerce jika kuantitas barang melampaui stok yang ada.
 */
public class ECommerceStokException {

    static class StokHabisException extends Exception {
        public StokHabisException(String pesan) {
            super(pesan);
        }
    }

    static void pesanBarang(int stokTersedia, int jumlahPesan) throws StokHabisException {
        if (jumlahPesan > stokTersedia) {
            throw new StokHabisException("Pesanan " + jumlahPesan + " unit ditolak. Stok tersedia: " + stokTersedia);
        }
        System.out.println("Pesanan " + jumlahPesan + " unit berhasil diproses!");
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 3: CUSTOM EXCEPTION STOK ===");
        try {
            pesanBarang(3, 5);
        } catch (StokHabisException e) {
            System.out.println("ORDER ERROR: " + e.getMessage());
        }
    }
}
