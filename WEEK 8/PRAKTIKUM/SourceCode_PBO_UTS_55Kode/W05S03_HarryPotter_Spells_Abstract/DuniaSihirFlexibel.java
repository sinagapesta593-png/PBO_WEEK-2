package W05S03_HarryPotter_Spells_Abstract;

import java.util.ArrayList;
import java.util.List;

/**
 * Modul 8 - Kasus 4: Sistem Fleksibel Penyihir & Koleksi Mantra
 * Penyihir menyimpan List<Mantra> polimorfik dan mengeksekusi efeknya.
 */
public class DuniaSihirFlexibel {

    abstract static class Mantra {
        private String nama;
        public Mantra(String nama) { this.nama = nama; }
        public String getNama() { return nama; }
        public abstract void efek();
    }

    static class Lumos extends Mantra {
        public Lumos() { super("Lumos"); }
        @Override
        public void efek() { System.out.println("Efek: Cahaya terang di ujung tongkat."); }
    }

    static class Penyihir {
        private String nama;
        private List<Mantra> daftarMantra = new ArrayList<>();

        public Penyihir(String nama) { this.nama = nama; }

        public void belajarMantra(Mantra m) {
            daftarMantra.add(m);
            System.out.println(nama + " mempelajari mantra " + m.getNama());
        }

        public void ucapkanSemua() {
            System.out.println("=== " + nama + " Mengucapkan Seluruh Mantra ===");
            for (Mantra m : daftarMantra) {
                System.out.print(m.getNama() + " -> ");
                m.efek();
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 4: DUNIA SIHIR FLEKSIBEL ===");
        Penyihir harry = new Penyihir("Harry Potter");
        harry.belajarMantra(new Lumos());
        harry.ucapkanSemua();
    }
}
