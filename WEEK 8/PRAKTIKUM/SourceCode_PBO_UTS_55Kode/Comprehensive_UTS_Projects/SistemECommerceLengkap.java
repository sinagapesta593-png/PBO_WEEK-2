package Comprehensive_UTS_Projects;

/**
 * Modul 11 - Kasus 5: Sistem E-Commerce Lengkap
 * Integrasi: Enkapsulasi, Subclassing, Overriding, Interfaces, Custom Exception, Try-Catch-Finally.
 */
public class SistemECommerceLengkap {

    static class PembayaranGagalException extends Exception {
        public PembayaranGagalException(String msg) { super(msg); }
    }

    interface IPaymentGateway {
        void proses(double jumlah) throws PembayaranGagalException;
    }

    static class QRISGateway implements IPaymentGateway {
        @Override
        public void proses(double jumlah) throws PembayaranGagalException {
            if (jumlah <= 0) {
                throw new PembayaranGagalException("Nominal pembayaran harus lebih besar dari 0!");
            }
            System.out.println("Pembayaran QRIS senilai Rp" + jumlah + " Berhasil dikonfirmasi.");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== COMPREHENSIVE 5: E-COMMERCE LENGKAP ===");
        IPaymentGateway qris = new QRISGateway();
        try {
            qris.proses(150000);
        } catch (PembayaranGagalException e) {
            System.out.println("TRANSAKSI ERROR: " + e.getMessage());
        } finally {
            System.out.println("Sesi Transaksi E-Commerce Selesai.");
        }
    }
}
