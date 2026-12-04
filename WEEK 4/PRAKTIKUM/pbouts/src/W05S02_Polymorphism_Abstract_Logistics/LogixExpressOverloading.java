package W05S02_Polymorphism_Abstract_Logistics;

/**
 * Modul 7 - Kasus 1: LOGIX Express - Hitung Ongkir (Method Overloading)
 * Compile-time polymorphism dengan variasi parameter hitungOngkir.
 */
public class LogixExpressOverloading {

    static class MesinTarif {
        // Overload 1: Berat dasar
        public double hitungOngkir(double beratKg) {
            return beratKg * 10000;
        }

        // Overload 2: Berat + Asuransi Barang
        public double hitungOngkir(double beratKg, double nilaiBarang) {
            return (beratKg * 10000) + (nilaiBarang * 0.01);
        }

        // Overload 3: Berat + Prioritas Express
        public double hitungOngkir(double beratKg, boolean isExpress) {
            double total = beratKg * 10000;
            return isExpress ? total + 20000 : total;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 1: LOGIX OVERLOADING TARIF ===");
        MesinTarif tarif = new MesinTarif();
        System.out.println("Ongkir Reguler (2 Kg)        : Rp" + tarif.hitungOngkir(2.0));
        System.out.println("Ongkir + Asuransi (Barang 5Jt): Rp" + tarif.hitungOngkir(2.0, 5000000.0));
        System.out.println("Ongkir Express (2 Kg)        : Rp" + tarif.hitungOngkir(2.0, true));
    }
}
