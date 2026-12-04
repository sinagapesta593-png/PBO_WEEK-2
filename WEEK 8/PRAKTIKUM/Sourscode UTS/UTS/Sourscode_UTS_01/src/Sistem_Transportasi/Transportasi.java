/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Transportasi;

/**
 *
 * @author Apostel M Simatupang
 */
// Abstract class untuk jenis transportasi
public abstract class Transportasi {
    protected String nama;

    public Transportasi(String nama) {
        this.nama = nama;
    }

    // Method abstract wajib diimplementasikan child class
    public abstract void mulaiPerjalanan();
}
