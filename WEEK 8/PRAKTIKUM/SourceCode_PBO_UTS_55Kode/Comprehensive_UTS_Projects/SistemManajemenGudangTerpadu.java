package Comprehensive_UTS_Projects;

/**
 * Modul 11 - Kasus 3: Sistem Manajemen Gudang Terpadu
 * Integrasi: Exception Handling Custom, Structuring Array, Polymorphism Stok.
 */
public class SistemManajemenGudangTerpadu {

    static class StokKurangException extends Exception {
        public StokKurangException(String msg) { super(msg); }
    }

    static class Gudang {
        private int stokTersedia = 20;

        public void kelolaKeluar(int jumlah) throws StokKurangException {
            if (jumlah > stokTersedia) {
                throw new StokKurangException("Stok tidak mencukupi untuk pengeluaran barang!");
            }
            stokTersedia -= jumlah;
            System.out.println("Pengeluaran barang " + jumlah + " unit berhasil. Sisa: " + stokTersedia);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== COMPREHENSIVE 3: MANAJEMEN GUDANG TERPADU ===");
        Gudang g = new Gudang();
        try {
            g.kelolaKeluar(25);
        } catch (StokKurangException e) {
            System.out.println("GUDANG ERROR: " + e.getMessage());
        }
    }
}
