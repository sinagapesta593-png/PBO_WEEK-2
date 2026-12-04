/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w7s3_028;

/**
 *
 * @author ADVAN
 */
public class Main { // Membuat class utama program

    public static void main(String[] args) { // Method utama untuk menjalankan program

        Buku buku = new Buku("Pemrograman Java", 1); // Membuat objek buku dengan stok satu
        Perpustakaan perpustakaan = new Perpustakaan(); // Membuat objek perpustakaan

        perpustakaan.tampilkanInformasi(buku); // Memanggil method informasi buku

        try { // Memulai blok yang berpotensi menghasilkan exception

            perpustakaan.pinjamBuku(buku); // Peminjaman pertama berhasil
            perpustakaan.pinjamBuku(buku); // Peminjaman kedua memicu exception karena stok habis

        } catch (StokBukuHabisException e) { // Menangkap exception buatan sendiri

            System.out.println("Terjadi kesalahan: " + e.getMessage()); // Menampilkan pesan kesalahan

        } finally { // Blok yang tetap dijalankan setelah try-catch selesai

            System.out.println("Proses peminjaman telah selesai."); // Menampilkan pesan penutup

        } // Mengakhiri blok try-catch-finally

        perpustakaan.tampilkanInformasi(buku); // Menampilkan informasi buku setelah proses

    } // Mengakhiri method main

} // Mengakhiri class Main
