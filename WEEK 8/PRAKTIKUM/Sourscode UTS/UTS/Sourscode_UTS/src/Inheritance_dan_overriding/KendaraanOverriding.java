/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inheritance_dan_overriding;

/**
 *
 * @author Apostel M Simatupang
 */
// Parent class
class Kendaraan {
    void bergerak() {
        System.out.println("Kendaraan sedang bergerak");
    }
}

// Child class mewarisi Kendaraan
class Mobil extends Kendaraan {
    @Override
    void bergerak() {
        System.out.println("Mobil berjalan di jalan raya");
    }
}

class Sepeda extends Kendaraan {
    @Override
    void bergerak() {
        System.out.println("Sepeda dikayuh");
    }
}

public class KendaraanOverriding {
    public static void main(String[] args) {
        Kendaraan k1 = new Mobil();
        Kendaraan k2 = new Sepeda();

        k1.bergerak();
        k2.bergerak();
    }
}