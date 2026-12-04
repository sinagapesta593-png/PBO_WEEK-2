package W05S02_Polymorphism_Abstract_Logistics;

/**
 * Modul 7 - Kasus 4: Tantangan Polimorfisme Array Armada
 * Iterasi array Parent Class untuk eksekusi method polymorphik angkutBarang().
 */
public class PolimorfismeArmadaEkspedisi {

    abstract static class KendaraanEkspedisi {
        protected String id;

        public KendaraanEkspedisi(String id) {
            this.id = id;
        }

        public abstract void angkutBarang(String barang);
    }

    static class MotorKurir extends KendaraanEkspedisi {
        public MotorKurir(String id) { super(id); }
        @Override
        public void angkutBarang(String barang) {
            System.out.println("Motor [" + id + "] mengangkut paket kecil: " + barang);
        }
    }

    static class MobilVan extends KendaraanEkspedisi {
        public MobilVan(String id) { super(id); }
        @Override
        public void angkutBarang(String barang) {
            System.out.println("Mobil Van [" + id + "] mengangkut dus kardus: " + barang);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 4: ARRAY ARMADA POLIMORFIK ===");
        KendaraanEkspedisi[] armada = new KendaraanEkspedisi[2];
        armada[0] = new MotorKurir("MTR-01");
        armada[1] = new MobilVan("VAN-02");

        // Loop polimorfik tanpa membedakan tipe spesifik
        for (KendaraanEkspedisi k : armada) {
            k.angkutBarang("Dokumen Penting");
        }
    }
}
