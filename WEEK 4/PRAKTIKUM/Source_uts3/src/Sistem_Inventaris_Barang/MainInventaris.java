/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Inventaris_Barang;

/**
 *
 * @author Apostel M Simatupang
 */
// Menjalankan program inventaris
public class MainInventaris {
    public static void main(String[] args) {
        Inventaris barang = new Inventaris("Keyboard", 10);

        System.out.println("Barang: " + barang.getNamaBarang());
        System.out.println("Stok awal: " + barang.getStok());

        barang.setStok(15);

        System.out.println("Stok terbaru: " + barang.getStok());

        barang.setStok(-5);
        System.out.println("Stok akhir: " + barang.getStok());
    }
}