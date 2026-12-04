/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Produk_Toko;

/**
 *
 * @author Apostel M Simatupang
 */
// Class utama untuk menguji method overloading
public class MainProduk {
    public static void main(String[] args) {
        ProdukToko produk = new ProdukToko();

        System.out.println("Harga satu produk: Rp"
                + produk.hitungHarga(10000));

        System.out.println("Harga tiga produk: Rp"
                + produk.hitungHarga(10000, 3));

        System.out.println("Harga setelah diskon: Rp"
                + produk.hitungHarga(10000, 3, 10));
    }
}
