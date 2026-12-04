/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w7s3_028;

/**
 *
 * @author ADVAN
 */
public class Perpustakaan { // Membuat class untuk mengelola peminjaman buku

    public void pinjamBuku(Buku buku) // Method untuk meminjam buku
            throws StokBukuHabisException { // Memberi tahu bahwa method bisa menghasilkan exception

        System.out.println("Memeriksa stok buku..."); // Menampilkan proses pemeriksaan

        if (buku.getStok() <= 0) { // Memeriksa apakah stok kosong
            throw new StokBukuHabisException( // Melempar exception buatan sendiri
                "Maaf, stok buku " + buku.getJudul() + " sudah habis!" // Pesan kesalahan
            ); // Mengakhiri perintah throw
        } // Mengakhiri kondisi if

        buku.kurangiStok(); // Mengurangi stok jika buku tersedia

        System.out.println("Buku berhasil dipinjam: " + buku.getJudul()); // Menampilkan hasil
        System.out.println("Sisa stok: " + buku.getStok()); // Menampilkan stok terbaru

    } // Mengakhiri method pinjamBuku

    public void tampilkanInformasi(Buku buku) { // Method untuk menampilkan informasi buku
        System.out.println("Judul buku: " + buku.getJudul()); // Menampilkan judul buku
        System.out.println("Stok tersedia: " + buku.getStok()); // Menampilkan stok buku
    } // Mengakhiri method tampilkanInformasi

} // Mengakhiri class Perpustakaan