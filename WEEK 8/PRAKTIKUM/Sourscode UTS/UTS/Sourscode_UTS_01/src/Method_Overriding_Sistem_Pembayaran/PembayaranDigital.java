/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Method_Overriding_Sistem_Pembayaran;

/**
 *
 * @author Apostel M Simatupang
 */
// Child class mewarisi class Pembayaran
public class PembayaranDigital extends Pembayaran {

    // Mengganti implementasi method dari parent class
    @Override
    public void prosesPembayaran() {
        System.out.println("Pembayaran dilakukan secara digital.");
    }
}
