/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Perpustakaan;

/**
 *
 * @author Apostel M Simatupang
 */
 // BukuDigital mewarisi class Buku
public class BukuDigital extends Buku {
    private double ukuranMB;

    public BukuDigital(String judul, double ukuranMB) {
        super(judul);
        this.ukuranMB = ukuranMB;
    }

    // Overriding method dari class Buku
    @Override
    public void tampilkanInfo() {
        System.out.println("Judul buku digital: " + judul);
        System.out.println("Ukuran file: " + ukuranMB + " MB");
    }
}
