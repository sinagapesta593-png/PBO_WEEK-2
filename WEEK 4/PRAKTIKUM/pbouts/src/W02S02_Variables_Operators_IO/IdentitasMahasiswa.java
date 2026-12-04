package W02S02_Variables_Operators_IO;

/**
 * Modul 2 - Kasus 1: Sistem Identitas Mahasiswa
 * Memperlihatkan penggunaan variabel, tipe data, output format, serta type casting.
 */
public class IdentitasMahasiswa {
    public static void main(String[] args) {
        System.out.println("=== KASUS 1: IDENTITAS MAHASISWA ===");
        // Deklarasi variabel dengan berbagai tipe data
        String nama = "Rian Pratama";
        int umur = 20;
        double ipk = 3.82;
        boolean statusAktif = true;

        // Type casting dari double ke int
        int ipkBuld = (int) ipk;

        // Display output
        System.out.println("Nama Mahasiswa : " + nama);
        System.out.println("Umur           : " + umur + " tahun");
        System.out.println("IPK Presisi    : " + ipk);
        System.out.println("IPK Pembulatan : " + ipkBuld + " (hasil casting)");
        System.out.println("Status Aktif   : " + statusAktif);
    }
}
