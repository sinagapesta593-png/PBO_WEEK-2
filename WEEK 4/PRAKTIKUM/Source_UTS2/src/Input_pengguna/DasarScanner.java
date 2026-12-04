/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Input_pengguna;

/**
 *
 * @author Apostel M Simatupang
 */
import java.util.Scanner;

// Program untuk membaca input dari pengguna
public class DasarScanner {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan NIM: ");
        String nim = input.nextLine();

        System.out.println("\nData Mahasiswa");
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);

        input.close();
    }
}
