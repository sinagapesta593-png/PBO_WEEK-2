
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADVAN
 */
public class SisaBagiPangkat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input dua angka
        System.out.print("Masukkan angka pertama: ");
        double angka1 = input.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = input.nextDouble();

        // Menghitung sisa bagi dan perpangkatan
        double sisaBagi = angka1 % angka2;
        double pangkat = Math.pow(angka1, angka2);

        // Menampilkan hasil
        System.out.println("Sisa bagi: " + (int) sisaBagi);
        System.out.println("Pangkat: " + (int) pangkat);
    }
}
    
}
