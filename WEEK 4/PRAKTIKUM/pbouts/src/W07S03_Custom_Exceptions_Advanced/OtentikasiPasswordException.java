package W07S03_Custom_Exceptions_Advanced;

/**
 * Modul 10 - Kasus 4: Custom Exception PasswordLemahException
 * Validasi kekuatan password (minimal 8 karakter dan mengandung angka).
 */
public class OtentikasiPasswordException {

    static class PasswordLemahException extends Exception {
        public PasswordLemahException(String pesan) {
            super(pesan);
        }
    }

    static void setPassword(String pass) throws PasswordLemahException {
        if (pass.length() < 8 || !pass.matches(".*\\d.*")) {
            throw new PasswordLemahException("Password terlalu lemah! Harus min 8 karakter dan mengandung angka.");
        }
        System.out.println("Password baru berhasil disimpan!");
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 4: CUSTOM EXCEPTION PASSWORD ===");
        try {
            setPassword("abc");
        } catch (PasswordLemahException e) {
            System.out.println("SECURITY ERROR: " + e.getMessage());
        }
    }
}
