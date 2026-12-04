package W03S03_ObjectClass_Constructors;

/**
 * Modul 5 - Kasus 2: Profil Pengguna Aplikasi
 * Demonstrasi Copy Constructor untuk menduplikasi profil objek secara aman.
 */
public class ProfilPenggunaSistem {

    static class UserProfile {
        private String username;
        private String email;

        // Parameterized Constructor
        public UserProfile(String username, String email) {
            this.username = username;
            this.email = email;
        }

        // Copy Constructor
        public UserProfile(UserProfile other) {
            this.username = other.username;
            this.email = other.email;
        }

        public void printInfo() {
            System.out.println("User: " + username + " | Email: " + email);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 2: PROFIL PENGGUNA SISTEM ===");
        UserProfile user1 = new UserProfile("johndoe", "john@example.com");
        UserProfile user2 = new UserProfile(user1); // Memakai Copy Constructor

        System.out.print("User Asli : "); user1.printInfo();
        System.out.print("User Hasil Copy: "); user2.printInfo();
    }
}
