/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Overloading;

/**
 *
 * @author ADVAN
 */
public class MesinTarif {
    // Variable instance untuk menyimpan kota asal pengiriman
    private String kotaAsal;

    // Constructor untuk menginisialisasi kota asal
    public MesinTarif(String kotaAsal) {
        this.kotaAsal = kotaAsal;
    }

    // Method Overloading 1: Menghitung ongkir standar berdasarkan berat (Kg)
    public double hitungOngkir(double beratKg) {
        return beratKg * 10000;
    }

    // Method Overloading 2: Menghitung ongkir berdasarkan berat + biaya asuransi (1% dari nilai barang)
    public double hitungOngkir(double beratKg, double nilaiBarang) {
        double biayaAsuransi = nilaiBarang * 0.01; // Menghitung 1% asuransi
        return (beratKg * 10000) + biayaAsuransi;
    }

    // Method Overloading 3: Menghitung ongkir berdasarkan berat + tambahan biaya pengiriman Express
    public double hitungOngkir(double beratKg, boolean isExpress) {
        double total = beratKg * 10000;
        if (isExpress) {
            total += 20000; // Biaya tambahan jika memilih layanan express
        }
        return total;
    }
}



