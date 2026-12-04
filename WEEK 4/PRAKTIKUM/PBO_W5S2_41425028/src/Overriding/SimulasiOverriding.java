/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Overriding;

/**
 *
 * @author ADVAN
 */
public class SimulasiOverriding {
    public static void main(String[] args) {
        System.out.println("=== INI METHOD OVERRIDING ===");

        // Referensi bertipe parent, objek aslinya KurirReguler
        KurirReguler k1 = new KurirReguler("Budi");

        // Referensi bertipe parent, objek aslinya KurirDrone (upcasting)
        KurirReguler k2 = new KurirDrone("Arka", "DRN-01");

        // Method yang jalan ditentukan JVM saat runtime berdasarkan objek aslinya
        k1.kirimBarang("Jl. Sudirman No. 10");     // versi KurirReguler
        k2.kirimBarang("Gedung Graha Lt. 5");      // versi KurirDrone
    }
}
