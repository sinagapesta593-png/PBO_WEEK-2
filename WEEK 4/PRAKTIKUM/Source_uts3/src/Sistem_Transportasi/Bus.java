/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Transportasi;

/**
 *
 * @author Apostel M Simatupang
 */
// Bus merupakan turunan Transportasi
public class Bus extends Transportasi {

    public Bus(String nama) {
        super(nama);
    }

    @Override
    public void mulaiPerjalanan() {
        System.out.println(nama + " berjalan di jalan raya.");
    }
}
