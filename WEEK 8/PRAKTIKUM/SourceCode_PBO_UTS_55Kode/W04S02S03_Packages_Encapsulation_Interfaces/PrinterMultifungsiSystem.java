package W04S02S03_Packages_Encapsulation_Interfaces;

/**
 * Modul 6 - Kasus 5: Printer Multifungsi
 * Interface Printer, Scanner, Fax pada kelas PrinterMultifungsi.
 */
public class PrinterMultifungsiSystem {

    interface ICetak {
        void cetakDokumen(String doc);
    }

    interface IScan {
        void scanDokumen();
    }

    static class MesinMultifungsi implements ICetak, IScan {
        @Override
        public void cetakDokumen(String doc) {
            System.out.println("Mencetak dokumen: " + doc);
        }

        @Override
        public void scanDokumen() {
            System.out.println("Melakukan pemindaian (scanning) kertas...");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 5: PRINTER MULTIFUNGSI ===");
        MesinMultifungsi m = new MesinMultifungsi();
        m.cetakDokumen("KST_Mahasiswa.pdf");
        m.scanDokumen();
    }
}
