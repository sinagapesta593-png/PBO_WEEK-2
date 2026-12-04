/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Overloading;

/**
 *
 * @author ADVAN
 */
public class SimulasiOverloading {
    public static void main(String[] args) {
        // Membuat objek MesinTarif dari kota Medan
        MesinTarif tarif = new MesinTarif("Medan");

        System.out.println("=== INI METHOD OVERLOADING ===");
        
        // Pemanggilan Method 1: Hanya berat
        System.out.println("Ongkir Biasa (2.0 Kg)          : Rp" + tarif.hitungOngkir(2.0));
        
        // Pemanggilan Method 2: Berat dan nilai barang (Asuransi)
        System.out.println("Ongkir + Asuransi (Barang 5Jt) : Rp" + tarif.hitungOngkir(2.0, 5000000.0));
        
        // Pemanggilan Method 3: Berat dan status express
        System.out.println("Ongkir Express (2.0 Kg)        : Rp" + tarif.hitungOngkir(2.0, true));
    }
    
    // Analisi:
// 1. Kenapa compiler bisa menentukan method sebelum program jalan?
//    Compiler memeriksa signature method, yaitu nama dan daftar parameter (jumlah, tipe, urutan). 
//    Argumen pada pemanggilan, misalnya (2.0), (2.0, 5000000.0), atau (2.0, true), sudah diketahui saat kompilasi. 
//    Karena itu compiler langsung bisa memilih overload yang cocok.

// 2. Kenapa int hitungOngkir(double) ditolak?
//    Parameternya sama persis dengan double hitungOngkir(double).
//    Tipe kembalian bukan bagian dari signature, sehingga compiler menganggap kedua method itu duplikat.
    
}
