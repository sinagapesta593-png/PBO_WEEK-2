package W07S03_Custom_Exceptions_Advanced;

/**
 * Modul 10 - Kasus 1: Custom Exception SaldoTidakCukupException
 * Menangani kesalahan bisnis khusus pada transaksi perbankan.
 */
public class SistemPerbankanCustomException {

    // Custom Exception
    static class SaldoTidakCukupException extends Exception {
        public SaldoTidakCukupException(String pesan) {
            super(pesan);
        }
    }

    static class Rekening {
        private double saldo;

        public Rekening(double saldo) { this.saldo = saldo; }

        public void tarikTunai(double jumlah) throws SaldoTidakCukupException {
            if (jumlah > saldo) {
                throw new SaldoTidakCukupException("Penarikan Rp" + jumlah + " gagal! Saldo hanya Rp" + saldo);
            }
            saldo -= jumlah;
            System.out.println("Penarikan Rp" + jumlah + " Berhasil. Sisa Saldo: Rp" + saldo);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 1: CUSTOM EXCEPTION SALDO ===");
        Rekening rek = new Rekening(100000);
        try {
            rek.tarikTunai(150000);
        } catch (SaldoTidakCukupException e) {
            System.out.println("DITANGKAP: " + e.getMessage());
        }
    }
}
