/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Pemesanan_Tiket;

/**
 *
 * @author Apostel M Simatupang
 */
// Class untuk mengelola pemesanan tiket
public class Tiket {
    private int stok;

    public Tiket(int stok) {
        this.stok = stok;
    }

    public void pesanTiket(int jumlah) {
        // Menolak jumlah tiket yang tidak valid
        if (jumlah <= 0) {
            throw new IllegalArgumentException(
                    "Jumlah tiket harus lebih dari nol");
        }

        // Memeriksa ketersediaan tiket
        if (jumlah > stok) {
            throw new IllegalArgumentException(
                    "Stok tiket tidak mencukupi");
        }

        stok -= jumlah;
        System.out.println("Pemesanan berhasil!");
        System.out.println("Sisa tiket: " + stok);
    }
}