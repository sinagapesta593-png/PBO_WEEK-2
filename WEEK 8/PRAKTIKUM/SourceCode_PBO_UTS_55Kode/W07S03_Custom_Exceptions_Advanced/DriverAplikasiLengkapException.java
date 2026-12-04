package W07S03_Custom_Exceptions_Advanced;

/**
 * Modul 10 - Kasus 5: Driver Aplikasi Lengkap Exception (Try-Catch-Finally-Throw-Throws)
 * Demonstrasi penggabungan seluruh elemen Exception handling dalam 1 aliran program.
 */
public class DriverAplikasiLengkapException {

    static class TransaksiGagalException extends Exception {
        public TransaksiGagalException(String msg) { super(msg); }
    }

    public static void eksekusiSistem(int kodeStatus) throws TransaksiGagalException {
        try {
            if (kodeStatus == 500) {
                throw new TransaksiGagalException("Server internal error (500)!");
            }
            System.out.println("Eksekusi Sistem Berjalan Lancar.");
        } catch (TransaksiGagalException e) {
            System.out.println("[Log Internal] Menangkap error status...");
            throw e; // Throw & Re-throw
        } finally {
            System.out.println("[Clean Up] Resource koneksi sistem berhasil dibersihkan.");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 5: DRIVER EXCEPTION LENGKAP ===");
        try {
            eksekusiSistem(500);
        } catch (TransaksiGagalException e) {
            System.out.println("[Main Driver Caught]: " + e.getMessage());
        }
    }
}
