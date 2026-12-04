package W05S03_HarryPotter_Spells_Abstract;

import java.util.ArrayList;
import java.util.List;

/**
 * Modul 8 - Kasus 5: Tantangan Sistem Pertahanan Hogwarts
 * Abstract class MantraPerlindungan dengan method aktifkan() dan nonaktifkan().
 */
public class PertahananHogwarts {

    abstract static class MantraPerlindungan {
        protected String nama;
        public MantraPerlindungan(String nama) { this.nama = nama; }
        public abstract void aktifkan();
        public abstract void nonaktifkan();
    }

    static class Protego extends MantraPerlindungan {
        public Protego() { super("Protego Totalum"); }
        @Override
        public void aktifkan() { System.out.println("[" + nama + "] Perisai pelindung sihir diaktifkan!"); }
        @Override
        public void nonaktifkan() { System.out.println("[" + nama + "] Perisai diruntuhkan."); }
    }

    static class SistemPertahanan {
        private List<MantraPerlindungan> benteng = new ArrayList<>();

        public void tambahMantra(MantraPerlindungan m) { benteng.add(m); }
        public void aktifkanSemua() {
            System.out.println("--- Mengaktifkan Pertahanan Hogwarts ---");
            for (MantraPerlindungan m : benteng) m.aktifkan();
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 5: PERTAHANAN HOGWARTS ===");
        SistemPertahanan sys = new SistemPertahanan();
        sys.tambahMantra(new Protego());
        sys.aktifkanSemua();
    }
}
