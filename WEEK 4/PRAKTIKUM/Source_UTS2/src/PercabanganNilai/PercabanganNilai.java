/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PercabanganNilai;

/**
 *
 * @author Apostel M Simatupang
 */
import java.util.Scanner;

// Menentukan kelulusan berdasarkan nilai
public class PercabanganNilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai: ");
        int nilai = input.nextInt();

        if (nilai >= 60 && nilai <= 100) {
            System.out.println("Lulus");
        } else if (nilai >= 0 && nilai < 60) {
            System.out.println("Tidak lulus");
        } else {
            System.out.println("Nilai tidak valid");
        }

        input.close();
    }
}