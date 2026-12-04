/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Perpustakaan;

/**
 *
 * @author Apostel M Simatupang
 */
// Class induk untuk semua jenis buku
public class Buku {
    protected String judul;

    public Buku(String judul) {
        this.judul = judul;
    }

    public void tampilkanInfo() {
        System.out.println("Judul buku: " + judul);
    }
}
