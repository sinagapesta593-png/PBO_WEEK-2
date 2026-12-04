package W03S02_Classes_Objects_Inheritance;

/**
 * Modul 4 - Kasus 4: Layanan Perbankan (Hierarchical Inheritance)
 * Parent Class: Rekening, Subclass: Tabungan dan Giro.
 */
public class LayananPerbankan {

    static class Rekening {
        protected String nomor;
        protected double saldo;

        public Rekening(String nomor, double saldo) {
            this.nomor = nomor;
            this.saldo = saldo;
        }
    }

    static class RekeningTabungan extends Rekening {
        private double bunga;

        public RekeningTabungan(String nomor, double saldo, double bunga) {
            super(nomor, saldo);
            this.bunga = bunga;
        }

        public void cetakTabungan() {
            System.out.println("[Tabungan] No: " + nomor + " | Saldo: Rp" + saldo + " | Bunga: " + (bunga * 100) + "%");
        }
    }

    static class RekeningGiro extends Rekening {
        private double limitKredit;

        public RekeningGiro(String nomor, double saldo, double limitKredit) {
            super(nomor, saldo);
            this.limitKredit = limitKredit;
        }

        public void cetakGiro() {
            System.out.println("[Giro] No: " + nomor + " | Saldo: Rp" + saldo + " | Limit Overdraft: Rp" + limitKredit);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 4: LAYANAN PERBANKAN ===");
        RekeningTabungan tab = new RekeningTabungan("TAB-01", 10000000, 0.03);
        RekeningGiro gir = new RekeningGiro("GIR-01", 25000000, 5000000);

        tab.cetakTabungan();
        gir.cetakGiro();
    }
}
