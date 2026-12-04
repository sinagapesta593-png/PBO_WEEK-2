package Comprehensive_UTS_Projects;

/**
 * Modul 11 - Kasus 4: Sistem Smart Campus Terpadu
 * Integrasi: Interface Presensi, Polymorphism Mahasiswa & Dosen, Enkapsulasi Identitas.
 */
public class SistemSmartCampusTerpadu {

    interface IPresensi {
        void catatKehadiran();
    }

    abstract static class CivitasAkademika implements IPresensi {
        protected String id;
        protected String nama;

        public CivitasAkademika(String id, String nama) {
            this.id = id;
            this.nama = nama;
        }
    }

    static class MahasiswaAktif extends CivitasAkademika {
        public MahasiswaAktif(String id, String nama) { super(id, nama); }
        @Override
        public void catatKehadiran() {
            System.out.println("Mahasiswa [" + nama + "] Tap-In Kartu RFID Kehadiran Kuliah.");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== COMPREHENSIVE 4: SMART CAMPUS TERPADU ===");
        IPresensi p = new MahasiswaAktif("11326099", "Bintang");
        p.catatKehadiran();
    }
}
