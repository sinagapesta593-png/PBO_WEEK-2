package W01S03_Procedural_VS_OOP;

/**
 * Modul 1 - Kasus 1: Sektor Perbankan
 * Komparasi Pemrograman Prosedural vs Pemrograman Berorientasi Objek (OOP)
 * Kasus: Perhitungan bunga dan manajemen saldo rekening bank.
 */
public class SektorPerbankan {

    // --- Pendekatan Prosedural ---
    // Fungsi terpisah untuk mengolah data eksternal
    public static double hitungBungaProsedural(double saldo, double sukuBunga) {
        return saldo * sukuBunga; // Mengembalikan jumlah bunga
    }

    // --- Pendekatan OOP ---
    // Kelas RekeningBank mengkapsulasi data (saldo) dan perilaku (hitungBunga)
    static class RekeningBank {
        private String noRekening;
        private double saldo;

        public RekeningBank(String noRekening, double saldo) {
            this.noRekening = noRekening;
            this.saldo = saldo;
        }

        public double hitungBunga(double sukuBunga) {
            return this.saldo * sukuBunga; // Mengakses saldo milik objek sendiri
        }

        public void tampilkanInfo() {
            System.out.println("Rekening: " + noRekening + " | Saldo: Rp" + saldo);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 1: SEKTOR PERBANKAN ===");
        // Demostrasi Prosedural
        double saldoProsedural = 5000000;
        double bungaProsedural = hitungBungaProsedural(saldoProsedural, 0.05);
        System.out.println("[Prosedural] Bunga Rekening: Rp" + bungaProsedural);

        // Demonstrasi OOP
        RekeningBank rekening = new RekeningBank("ACC-101", 5000000);
        rekening.tampilkanInfo();
        System.out.println("[OOP] Bunga Rekening: Rp" + rekening.hitungBunga(0.05));
    }
}
