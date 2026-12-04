package W04S02S03_Packages_Encapsulation_Interfaces;

/**
 * Modul 6 - Kasus 3: E-Commerce Payment Gateway
 * Interface IPaymentProcessor dengan implementasi KartuKreditProcessor dan EWalletProcessor.
 */
public class ECommercePaymentGateway {

    interface IPaymentProcessor {
        boolean prosesBayar(double jumlah);
    }

    static class KartuKreditProcessor implements IPaymentProcessor {
        @Override
        public boolean prosesBayar(double jumlah) {
            System.out.println("Memproses pembayaran Rp" + jumlah + " via Kartu Kredit... SUCCESS");
            return true;
        }
    }

    static class EWalletProcessor implements IPaymentProcessor {
        @Override
        public boolean prosesBayar(double jumlah) {
            System.out.println("Memproses pembayaran Rp" + jumlah + " via E-Wallet QRIS... SUCCESS");
            return true;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 3: PAYMENT GATEWAY ===");
        IPaymentProcessor p1 = new KartuKreditProcessor();
        IPaymentProcessor p2 = new EWalletProcessor();

        p1.prosesBayar(500000);
        p2.prosesBayar(75000);
    }
}
