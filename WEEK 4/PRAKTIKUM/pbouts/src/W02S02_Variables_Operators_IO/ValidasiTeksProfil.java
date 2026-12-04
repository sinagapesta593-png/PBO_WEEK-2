package W02S02_Variables_Operators_IO;

/**
 * Modul 2 - Kasus 4: Validasi & Manipulasi Teks Profil User
 * Memperlihatkan metode dasar class String seperti length(), charAt(), dan contains().
 */
public class ValidasiTeksProfil {
    public static void main(String[] args) {
        System.out.println("=== KASUS 4: VALIDASI TEKS PROFIL ===");
        String bio = "Pengembang Software Berbakat Del";

        int panjangBio = bio.length();
        char karakterPertama = bio.charAt(0);
        boolean adaKataDel = bio.contains("Del");

        System.out.println("Teks Bio       : \"" + bio + "\"");
        System.out.println("Panjang Teks   : " + panjangBio + " karakter");
        System.out.println("Karakter Awal  : " + karakterPertama);
        System.out.println("Mengandung 'Del': " + adaKataDel);
    }
}
