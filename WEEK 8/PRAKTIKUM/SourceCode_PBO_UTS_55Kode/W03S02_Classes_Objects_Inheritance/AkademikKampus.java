package W03S02_Classes_Objects_Inheritance;

/**
 * Modul 4 - Kasus 1: Sistem Akademik Kampus
 * Memperlihatkan deklarasi class dasar, pembuatan atribut, constructor, dan instansiasi objek.
 */
public class AkademikKampus {

    static class Mahasiswa {
        private String nim;
        private String nama;

        public Mahasiswa(String nim, String nama) {
            this.nim = nim;
            this.nama = nama;
        }

        public void tampilkanData() {
            System.out.println("NIM: " + nim + " | Nama: " + nama);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 1: AKADEMIK KAMPUS ===");
        Mahasiswa m1 = new Mahasiswa("11326001", "Dina Maria");
        Mahasiswa m2 = new Mahasiswa("11326002", "Erick Thohir");

        m1.tampilkanData();
        m2.tampilkanData();
    }
}
