/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Pemesanan_Tiket;

/**
 *
 * @author Apostel M Simatupang
 */
// Program utama pemesanan tiket
public class MainTiket {
    public static void main(String[] args) {
        Tiket tiket = new Tiket(10);

        try {
            tiket.pesanTiket(3);
            tiket.pesanTiket(20);
        } catch (IllegalArgumentException e) {
            // Menampilkan pesan kesalahan
            System.out.println("Pemesanan gagal: " + e.getMessage());
        }

        System.out.println("Program tetap berjalan.");
    }
}