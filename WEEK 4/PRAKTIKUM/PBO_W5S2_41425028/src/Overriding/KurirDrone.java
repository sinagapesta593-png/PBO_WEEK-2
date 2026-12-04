/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Overriding;

/**
 *
 * @author ADVAN
 */

public class KurirDrone extends KurirReguler {
    private String idDrone; // atribut khusus drone

    // Constructor: memanggil constructor parent via super(), lalu isi idDrone
    public KurirDrone(String nama, String idDrone) {
        super(nama);
        this.idDrone = idDrone;
    }

    // @Override: menandakan method ini menimpa method milik parent.
    // Jika nama/parameter tidak cocok dengan parent, compiler akan error.
    @Override
    public void kirimBarang(String alamat) {
        System.out.println("Unit Drone [" + idDrone + "] operator " + nama +
                " terbang mengantar paket langsung ke koordinat: " + alamat);
    }
}
           