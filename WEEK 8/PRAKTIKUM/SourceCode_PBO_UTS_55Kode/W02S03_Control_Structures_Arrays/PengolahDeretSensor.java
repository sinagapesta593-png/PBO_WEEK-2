package W02S03_Control_Structures_Arrays;

/**
 * Modul 3 - Kasus 2: Pengolah Deret Sensor Suhu (Fibonacci & Prima)
 * Menggunakan perulangan dan kondisi logika untuk menghasilkan deret dan mengecek nomor sensor.
 */
public class PengolahDeretSensor {
    public static void main(String[] args) {
        System.out.println("=== KASUS 2: DERET SENSOR SUHU ===");
        int count = 8;
        System.out.print("Deret Fibonacci Sensor: ");
        int a = 0, b = 1;
        for (int i = 0; i < count; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();

        // Cek ID Sensor Prima
        int sensorID = 29;
        boolean isPrime = true;
        for (int i = 2; i <= Math.sqrt(sensorID); i++) {
            if (sensorID % i == 0) {
                isPrime = false;
                break;
            }
        }
        System.out.println("Sensor ID " + sensorID + (isPrime ? " adalah Prima" : " Bukan Prima"));
    }
}
