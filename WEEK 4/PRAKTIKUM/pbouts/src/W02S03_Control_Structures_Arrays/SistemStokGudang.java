package W02S03_Control_Structures_Arrays;

/**
 * Modul 3 - Kasus 1: Sistem Pengolahan Stok Gudang
 * Menggunakan Array 1D dan Perulangan for untuk mencari stok maksimum, minimum, dan rata-rata.
 */
public class SistemStokGudang {
    public static void main(String[] args) {
        System.out.println("=== KASUS 1: SISTEM STOK GUDANG ===");
        int[] stokBarang = {45, 12, 89, 34, 67, 100, 23};

        int total = 0;
        int maxStok = stokBarang[0];
        int minStok = stokBarang[0];

        for (int stok : stokBarang) {
            total += stok;
            if (stok > maxStok) maxStok = stok;
            if (stok < minStok) minStok = stok;
        }

        double rataRata = (double) total / stokBarang.length;

        System.out.println("Total Item di Gudang: " + total);
        System.out.println("Stok Terbanyak      : " + maxStok);
        System.out.println("Stok Terdapat Sedikit: " + minStok);
        System.out.printf("Rata-rata Stok      : %.2f\n", rataRata);
    }
}
