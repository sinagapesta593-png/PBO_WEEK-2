/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.PerulanganArray to edit this template
 */
package PerulanganArray;

/**
 *
 * @author Apostel M Simatupang
 */
 // Menampilkan data nilai menggunakan array
public class PerulanganArray {
    public static void main(String[] args) {
        int[] nilai = {80, 75, 90, 85, 70};
        int total = 0;

        // Menampilkan semua nilai
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Nilai ke-" + (i + 1) + ": " + nilai[i]);
            total += nilai[i];
        }

        // Menghitung rata-rata
        double rataRata = (double) total / nilai.length;

        System.out.println("Total nilai: " + total);
        System.out.println("Rata-rata: " + rataRata);
    }
}
