package W01S03_Procedural_VS_OOP;

/**
 * Modul 1 - Kasus 4: Toko Buku Online
 * Komparasi Prosedural vs OOP pada kalkulasi total harga pembelian buku.
 */
public class TokoBuku {

    // --- Prosedural ---
    public static double hitungTotalBeliProsedural(int jumlah, double hargaSatuan) {
        return jumlah * hargaSatuan;
    }

    // --- OOP ---
    static class Buku {
        private String judul;
        private double harga;

        public Buku(String judul, double harga) {
            this.judul = judul;
            this.harga = harga;
        }

        public double hitungSubtotal(int jumlah) {
            return harga * jumlah;
        }

        public void cetakNota(int jumlah) {
            System.out.println("Buku: " + judul + " x" + jumlah + " = Rp" + hitungSubtotal(jumlah));
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 4: TOKO BUKU ONLINE ===");
        // Prosedural
        System.out.println("[Prosedural] Total Buku: Rp" + hitungTotalBeliProsedural(2, 85000));

        // OOP
        Buku bukuPBO = new Buku("Pemrograman Berorientasi Objek Java", 85000);
        bukuPBO.cetakNota(2);
    }
}
