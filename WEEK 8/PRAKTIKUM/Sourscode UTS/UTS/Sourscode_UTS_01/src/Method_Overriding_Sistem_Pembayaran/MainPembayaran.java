/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Method_Overriding_Sistem_Pembayaran;

/**
 *
 * @author Apostel M Simatupang
 */
// Class utama untuk menjalankan program
public class MainPembayaran {

    public static void main(String[] args) {

        // Object parent yang merujuk ke child class
        Pembayaran p1 = new PembayaranTunai();
        Pembayaran p2 = new PembayaranDigital();

        // Memanggil method yang sudah di-override
        p1.prosesPembayaran();
        p2.prosesPembayaran();
    }
}
