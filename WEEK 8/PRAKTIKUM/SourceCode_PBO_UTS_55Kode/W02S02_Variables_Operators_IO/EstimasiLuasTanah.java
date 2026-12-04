package W02S02_Variables_Operators_IO;

/**
 * Modul 2 - Kasus 3: Estimasi Luas dan Harga Tanah
 * Menggunakan operator aritmatika dan rumus geospasial dasar.
 */
public class EstimasiLuasTanah {
    public static void main(String[] args) {
        System.out.println("=== KASUS 3: ESTIMASI LUAS TANAH ===");
        double panjangMeter = 25.5;
        double lebarMeter = 12.0;
        double hargaPerMeterPersegi = 2500000.0;

        double luas = panjangMeter * lebarMeter;
        double totalHarga = luas * hargaPerMeterPersegi;

        System.out.println("Panjang Tanah  : " + panjangMeter + " m");
        System.out.println("Lebar Tanah    : " + lebarMeter + " m");
        System.out.println("Luas Tanah     : " + luas + " m2");
        System.out.println("Total Est.Harga: Rp" + totalHarga);
    }
}
