package W03S03_ObjectClass_Constructors;

/**
 * Modul 5 - Kasus 5: Dokumen Digital
 * Demonstrasi penggunaan interface Cloneable dan method clone().
 */
public class KloningDokumenDigital {

    static class Dokumen implements Cloneable {
        private String judul;
        private String isi;

        public Dokumen(String judul, String isi) {
            this.judul = judul;
            this.isi = isi;
        }

        @Override
        public Object clone() throws CloneNotSupportedException {
            return super.clone();
        }

        public void infoDokumen() {
            System.out.println("Dokumen: " + judul + " | Isi: \"" + isi + "\"");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 5: KLONING DOKUMEN DIGITAL ===");
        try {
            Dokumen doc1 = new Dokumen("Laporan UTS", "Laporan modul OOP PBO");
            Dokumen doc2 = (Dokumen) doc1.clone();

            doc1.infoDokumen();
            doc2.infoDokumen();
            System.out.println("Apakah objek doc1 dan doc2 identik fisik? " + (doc1 == doc2));
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
    }
}
