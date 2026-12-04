package W07S03_Custom_Exceptions_Advanced;

/**
 * Modul 10 - Kasus 2: Custom Exception FormatEmailInvalidException
 * Validasi string format email saat pendaftaran user baru.
 */
public class ValidasiPendaftaranCustomException {

    static class FormatEmailInvalidException extends Exception {
        public FormatEmailInvalidException(String pesan) {
            super(pesan);
        }
    }

    public static void mendaftar(String email) throws FormatEmailInvalidException {
        if (!email.contains("@") || !email.contains(".")) {
            throw new FormatEmailInvalidException("Email '" + email + "' tidak valid! Harus mengandung '@' dan '.'");
        }
        System.out.println("Pendaftaran email '" + email + "' berhasil!");
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 2: CUSTOM EXCEPTION EMAIL ===");
        try {
            mendaftar("user_del_gmail.com");
        } catch (FormatEmailInvalidException e) {
            System.out.println("ERROR REGISTRASI: " + e.getMessage());
        }
    }
}
