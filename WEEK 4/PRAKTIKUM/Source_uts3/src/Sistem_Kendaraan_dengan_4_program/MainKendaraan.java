/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Kendaraan_dengan_4_program;

/**
 *
 * @author Apostel M Simatupang
 */
// Class utama untuk menjalankan program
public class MainKendaraan {

    public static void main(String[] args) {

        Kendaraan k1 = new Mobil();
        Kendaraan k2 = new Sepeda();

        k1.bergerak();
        k2.bergerak();
    }
}