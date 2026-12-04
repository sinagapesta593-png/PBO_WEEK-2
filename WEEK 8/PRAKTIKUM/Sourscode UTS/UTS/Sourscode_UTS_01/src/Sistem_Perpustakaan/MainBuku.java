/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Perpustakaan;

/**
 *
 * @author Apostel M Simatupang
 */
// Class utama untuk menjalankan program
public class MainBuku {
    public static void main(String[] args) {
        Buku buku = new Buku("Pemrograman Java");
        Buku digital = new BukuDigital("Belajar PBO", 5.5);

        buku.tampilkanInfo();
        System.out.println();

        digital.tampilkanInfo();
    }
}