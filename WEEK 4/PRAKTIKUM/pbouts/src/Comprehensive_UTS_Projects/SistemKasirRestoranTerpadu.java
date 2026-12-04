package Comprehensive_UTS_Projects;

/**
 * Modul 11 - Kasus 2: Sistem Kasir Restoran Terpadu
 * Integrasi: Encapsulation, Interface Pembayaran, Polymorphism Menu.
 */
public class SistemKasirRestoranTerpadu {

    interface IBayar {
        void bayar(double total);
    }

    abstract static class ItemKuliner {
        private String nama;
        private double harga;

        public ItemKuliner(String nama, double harga) {
            this.nama = nama;
            this.harga = harga;
        }
        public String getNama() { return nama; }
        public double getHarga() { return harga; }
        public abstract void sajikan();
    }

    static class MakananSpecial extends ItemKuliner {
        public MakananSpecial(String nama, double harga) { super(nama, harga); }
        @Override
        public void sajikan() {
            System.out.println("Menyajikan " + getNama() + " panas dengan garnish spesial.");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== COMPREHENSIVE 2: KASIR RESTORAN TERPADU ===");
        ItemKuliner item = new MakananSpecial("Steak Wagyu A5", 450000);
        item.sajikan();
        System.out.println("Total Tagihan: Rp" + item.getHarga());
    }
}
