/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Transportasi;

/**
 *
 * @author Apostel M Simatupang
 */
// Program utama transportasi
public class MainTransportasi {
    public static void main(String[] args) {
        Transportasi t1 = new Bus("Bus Kota");
        Transportasi t2 = new Kereta("Kereta Api");

        t1.mulaiPerjalanan();
        t2.mulaiPerjalanan();
    }
}