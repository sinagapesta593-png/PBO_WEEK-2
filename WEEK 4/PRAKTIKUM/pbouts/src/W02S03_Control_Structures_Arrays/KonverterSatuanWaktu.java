package W02S03_Control_Structures_Arrays;

/**
 * Modul 3 - Kasus 5: Konverter Satuan Waktu Operasional
 * Mengkonversi total detik ke format Jam:Menit:Detik dan sebaliknya.
 */
public class KonverterSatuanWaktu {
    public static void main(String[] args) {
        System.out.println("=== KASUS 5: KONVERTER WAKTU ===");
        int totalDetikInput = 7385; // 2 Jam, 3 Menit, 5 Detik

        int jam = totalDetikInput / 3600;
        int sisa = totalDetikInput % 3600;
        int menit = sisa / 60;
        int detik = sisa % 60;

        System.out.printf("Input: %d detik -> Format HH:MM:SS = %02d:%02d:%02d\n", 
                          totalDetikInput, jam, menit, detik);

        // Rekonstruksi balik ke detik
        int totalDetikKembali = (jam * 3600) + (menit * 60) + detik;
        System.out.println("Rekonstruksi kembali -> " + totalDetikKembali + " detik");
    }
}
