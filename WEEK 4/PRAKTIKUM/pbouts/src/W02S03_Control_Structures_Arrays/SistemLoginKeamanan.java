package W02S03_Control_Structures_Arrays;

/**
 * Modul 3 - Kasus 3: Simulasi Sistem Login Keamanan Berlapis
 * Menggunakan loop while dan kontrol percobaan limit login.
 */
public class SistemLoginKeamanan {
    public static void main(String[] args) {
        System.out.println("=== KASUS 3: LOGIN KEAMANAN BERLAPIS ===");
        String usernameBenar = "admin_del";
        String passwordBenar = "Del2026Secure";

        // Simulasi data percobaan input
        String[] inputUser = {"user", "admin_del", "admin_del"};
        String[] inputPass = {"123", "salah", "Del2026Secure"};

        int maxPercobaan = 3;
        boolean loginBerhasil = false;

        for (int i = 0; i < maxPercobaan; i++) {
            System.out.println("Percobaan Ke-" + (i + 1));
            if (inputUser[i].equals(usernameBenar) && inputPass[i].equals(passwordBenar)) {
                System.out.println("-> Login Berhasil! Selamat Datang.");
                loginBerhasil = true;
                break;
            } else {
                System.out.println("-> Kredensial Salah.");
            }
        }

        if (!loginBerhasil) {
            System.out.println("-> Akun Terkunci karena kegagalan berulang!");
        }
    }
}
