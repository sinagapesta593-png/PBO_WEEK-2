package W03S03_ObjectClass_Constructors;

/**
 * Modul 5 - Kasus 3: Rekening Kredit
 * Demonstrasi Constructor Overloading (Default, Parameterized 1, Parameterized 2).
 */
public class RekeningKreditInisial {

    static class KartuKredit {
        private String nomorKartu;
        private double limitKredit;

        // Default Constructor
        public KartuKredit() {
            this.nomorKartu = "0000-0000-0000-0000";
            this.limitKredit = 5000000;
        }

        // Parameterized Constructor 1
        public KartuKredit(String nomorKartu) {
            this.nomorKartu = nomorKartu;
            this.limitKredit = 10000000;
        }

        // Parameterized Constructor 2
        public KartuKredit(String nomorKartu, double limitKredit) {
            this.nomorKartu = nomorKartu;
            this.limitKredit = limitKredit;
        }

        public void infoKartu() {
            System.out.println("Kartu: " + nomorKartu + " | Limit: Rp" + limitKredit);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 3: REKENING KREDIT ===");
        KartuKredit k1 = new KartuKredit();
        KartuKredit k2 = new KartuKredit("4567-8901-2345-6789");
        KartuKredit k3 = new KartuKredit("5412-9999-8888-7777", 50000000);

        k1.infoKartu();
        k2.infoKartu();
        k3.infoKartu();
    }
}
