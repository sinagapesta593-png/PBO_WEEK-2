package Comprehensive_UTS_Projects;

/**
 * Modul 11 - Kasus 1: Sistem Perbankan Terpadu
 * Integrasi: Interface, Abstract Class, Polymorphism, & Exception Handling.
 */
public class SistemPerbankanTerpadu {

    interface IPajak {
        double hitungPajak(double saldo);
    }

    abstract static class RekeningUtama implements IPajak {
        protected String noRek;
        protected double saldo;

        public RekeningUtama(String noRek, double saldo) {
            this.noRek = noRek;
            this.saldo = saldo;
        }

        public abstract void prosesBunga();
    }

    static class TabunganBisnis extends RekeningUtama {
        public TabunganBisnis(String noRek, double saldo) {
            super(noRek, saldo);
        }

        @Override
        public void prosesBunga() {
            saldo += saldo * 0.05;
            System.out.println("Bunga bisnis 5% ditambahkan. Saldo baru: Rp" + saldo);
        }

        @Override
        public double hitungPajak(double saldo) {
            return saldo * 0.10; // Pajak 10%
        }
    }

    public static void main(String[] args) {
        System.out.println("=== COMPREHENSIVE 1: PERBANKAN TERPADU ===");
        RekeningUtama rek = new TabunganBisnis("BIS-777", 50000000);
        rek.prosesBunga();
        System.out.println("Estimasi Pajak Saldo: Rp" + rek.hitungPajak(50000000));
    }
}
