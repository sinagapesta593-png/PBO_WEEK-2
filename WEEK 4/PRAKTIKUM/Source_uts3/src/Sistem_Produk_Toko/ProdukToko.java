   /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Produk_Toko;

/**
 *
 * @author Apostel M Simatupang
 */
// Class untuk menghitung harga produk
public class ProdukToko {

    // Menghitung harga satu produk
    public double hitungHarga(double harga) {
        return harga;
    }

    // Overloading dengan parameter jumlah
    public double hitungHarga(double harga, int jumlah) {
        return harga * jumlah;
    }

    // Overloading dengan diskon
    public double hitungHarga(double harga, int jumlah, double diskon) {
        double total = harga * jumlah;
        return total - (total * diskon / 100);
    }
}