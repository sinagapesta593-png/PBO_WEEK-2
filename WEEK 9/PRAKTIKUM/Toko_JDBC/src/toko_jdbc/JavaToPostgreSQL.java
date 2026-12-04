/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package toko_jdbc;

/**
 *
 * @author ADVAN
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class JavaToPostgreSQL {

    // Scanner statis untuk membaca input dari terminal/console
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int pilihan;

        // Perulangan menu utama agar pengguna bisa menguji seluruh fitur CRUD
        do {
            System.out.println("==========================================");
            System.out.println("        MENU MANAJEMEN DATA BARANG        ");
            System.out.println("==========================================");
            System.out.println("1. Tampilkan Semua Barang");
            System.out.println("2. Cari Barang berdasarkan Kode");
            System.out.println("3. Cari Barang berdasarkan Nama");
            System.out.println("4. Tambah Data Barang");
            System.out.println("5. Ubah Data Barang");
            System.out.println("6. Hapus Data Barang");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            // Membaca pilihan menu dan membersihkan karakter newline tersisa
            pilihan = Integer.parseInt(input.nextLine().trim());

            switch (pilihan) {
                case 1:
                    tampilSemuaBarang();
                    break;
                case 2:
                    cariBarangByKode(); // Tugas poin 1
                    break;
                case 3:
                    cariBarangByNama(); // Tugas poin 2
                    break;
                case 4:
                    tambahBarang();     // Tugas poin 3
                    break;
                case 5:
                    ubahBarang();       // Tugas poin 4
                    break;
                case 6:
                    hapusBarang();      // Tugas poin 5
                    break;
                case 0:
                    System.out.println("Program selesai. Terima kasih.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.\n");
            }
        } while (pilihan != 0);
    }

    /**
     * Menampilkan seluruh data dari tabel barang.
     */
    static void tampilSemuaBarang() {
        String query = "SELECT kode, nama, kategori, hargabeli, hargajual, stok FROM barang ORDER BY kode";

        // Menggunakan try-with-resources agar Connection, PreparedStatement, dan ResultSet tertutup otomatis
        try (Connection conn = koneksiPostgres.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            cetakHasilBarang(rs);
        } catch (SQLException e) {
            System.out.println("Gagal menampilkan data barang: " + e.getMessage());
        }
    }

    /**
     * Tugas 1: Mencari dan menampilkan data barang berdasarkan input kode barang.
     */
    static void cariBarangByKode() {
        System.out.print("Input Kode barang: ");
        String kode = input.nextLine().trim();

        // Menggunakan parameter (?) pada PreparedStatement untuk mencegah SQL Injection
        String query = "SELECT kode, nama, kategori, hargabeli, hargajual, stok FROM barang WHERE kode = ?";

        try (Connection conn = koneksiPostgres.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            // Mengisi parameter pertama (?) dengan nilai kode barang
            stmt.setString(1, kode);

            try (ResultSet rs = stmt.executeQuery()) {
                cetakHasilBarang(rs);
            }
        } catch (SQLException e) {
            System.out.println("Gagal mencari barang berdasarkan kode: " + e.getMessage());
        }
    }

    /**
     * Tugas 2: Mencari dan menampilkan data barang berdasarkan input nama barang.
     */
    static void cariBarangByNama() {
        System.out.print("Input Nama barang: ");
        String nama = input.nextLine().trim();

        // ILIKE melakukan pencarian teks tanpa membedakan huruf besar/kecil di PostgreSQL
        String query = "SELECT kode, nama, kategori, hargabeli, hargajual, stok FROM barang WHERE nama ILIKE ? ORDER BY kode";

        try (Connection conn = koneksiPostgres.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            // Wildcard % memungkinkan pencocokan sebagian kata pada nama barang
            stmt.setString(1, "%" + nama + "%");

            try (ResultSet rs = stmt.executeQuery()) {
                cetakHasilBarang(rs);
            }
        } catch (SQLException e) {
            System.out.println("Gagal mencari barang berdasarkan nama: " + e.getMessage());
        }
    }

    /**
     * Tugas 3: Menambahkan data barang baru ke dalam tabel barang.
     */
    static void tambahBarang() {
        System.out.println("--- TAMBAH DATA BARANG ---");
        System.out.print("Kode barang : ");
        String kode = input.nextLine().trim();
        System.out.print("Nama barang : ");
        String nama = input.nextLine().trim();
        System.out.print("Kategori    : ");
        String kategori = input.nextLine().trim();
        System.out.print("Harga beli  : ");
        double hargaBeli = Double.parseDouble(input.nextLine().trim());
        System.out.print("Harga jual  : ");
        double hargaJual = Double.parseDouble(input.nextLine().trim());
        System.out.print("Stok        : ");
        int stok = Integer.parseInt(input.nextLine().trim());

        String query = "INSERT INTO barang (kode, nama, kategori, hargabeli, hargajual, stok) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = koneksiPostgres.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            // Mengikat setiap nilai input ke placeholder (?) sesuai urutan kolom
            stmt.setString(1, kode);
            stmt.setString(2, nama);
            stmt.setString(3, kategori);
            stmt.setDouble(4, hargaBeli);
            stmt.setDouble(5, hargaJual);
            stmt.setInt(6, stok);

            // executeUpdate() mengembalikan jumlah baris yang berhasil ditambahkan
            int barisTerpengaruh = stmt.executeUpdate();
            if (barisTerpengaruh > 0) {
                System.out.println("Data barang berhasil ditambahkan.\n");
            }
        } catch (SQLException e) {
            System.out.println("Gagal menambahkan data barang: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Input harga atau stok harus berupa angka yang valid.\n");
        }
    }

    /**
     * Tugas 4: Mengubah data barang yang sudah ada berdasarkan kode barang.
     */
    static void ubahBarang() {
        System.out.println("--- UBAH DATA BARANG ---");
        System.out.print("Masukkan Kode barang yang ingin diubah: ");
        String kode = input.nextLine().trim();

        System.out.print("Nama barang baru : ");
        String nama = input.nextLine().trim();
        System.out.print("Kategori baru    : ");
        String kategori = input.nextLine().trim();
        System.out.print("Harga beli baru  : ");
        double hargaBeli = Double.parseDouble(input.nextLine().trim());
        System.out.print("Harga jual baru  : ");
        double hargaJual = Double.parseDouble(input.nextLine().trim());
        System.out.print("Stok baru        : ");
        int stok = Integer.parseInt(input.nextLine().trim());

        String query = "UPDATE barang SET nama = ?, kategori = ?, hargabeli = ?, hargajual = ?, stok = ? WHERE kode = ?";

        try (Connection conn = koneksiPostgres.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, nama);
            stmt.setString(2, kategori);
            stmt.setDouble(3, hargaBeli);
            stmt.setDouble(4, hargaJual);
            stmt.setInt(5, stok);
            stmt.setString(6, kode); // Parameter ke-6 untuk klausa WHERE kode = ?

            int barisTerpengaruh = stmt.executeUpdate();
            if (barisTerpengaruh > 0) {
                System.out.println("Data barang dengan kode " + kode + " berhasil diubah.\n");
            } else {
                System.out.println("Data barang dengan kode " + kode + " tidak ditemukan.\n");
            }
        } catch (SQLException e) {
            System.out.println("Gagal mengubah data barang: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Input harga atau stok harus berupa angka yang valid.\n");
        }
    }

    /**
     * Tugas 5: Menghapus data barang dari tabel barang berdasarkan kode barang.
     */
    static void hapusBarang() {
        System.out.println("--- HAPUS DATA BARANG ---");
        System.out.print("Masukkan Kode barang yang ingin dihapus: ");
        String kode = input.nextLine().trim();

        String query = "DELETE FROM barang WHERE kode = ?";

        try (Connection conn = koneksiPostgres.getDBConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, kode);

            int barisTerpengaruh = stmt.executeUpdate();
            if (barisTerpengaruh > 0) {
                System.out.println("Data barang dengan kode " + kode + " berhasil dihapus.\n");
            } else {
                System.out.println("Data barang dengan kode " + kode + " tidak ditemukan.\n");
            }
        } catch (SQLException e) {
            System.out.println("Gagal menghapus data barang: " + e.getMessage());
        }
    }

    /**
     * Method bantu untuk mencetak isi ResultSet sesuai format output praktikum.
     */
    static void cetakHasilBarang(ResultSet rs) throws SQLException {
        int jumlah = 0;

        System.out.println("DAFTAR BARANG");
        while (rs.next()) {
            System.out.println("Kode barang: " + rs.getString("kode"));
            System.out.println("Nama barang: " + rs.getString("nama"));
            System.out.println("Kategori   : " + rs.getString("kategori"));
            System.out.println("Harga beli : " + rs.getDouble("hargabeli"));
            System.out.println("Harga jual : " + rs.getDouble("hargajual"));
            System.out.println("Stok       : " + rs.getInt("stok"));
            System.out.println("----------------------------------------");
            jumlah++;
        }

        System.out.println("Jumlah barang: " + jumlah);
        System.out.println();
    }
}