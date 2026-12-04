/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.MenuSwitch to edit this template
 */
package MenuSwitch;

/**
 *
 * @author Apostel M Simatupang
 */
import java.util.Scanner;

// Program menu sederhana menggunakan switch
public class MenuSwitch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== MENU ===");
        System.out.println("1. Lihat Profil");
        System.out.println("2. Lihat Program Studi");
        System.out.println("3. Keluar");
        System.out.print("Pilih menu: ");

        int pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                System.out.println("Profil Mahasiswa");
                break;
            case 2:
                System.out.println("D4 Teknologi Rekayasa Perangkat Lunak");
                break;
            case 3:
                System.out.println("Program selesai");
                break;
            default:
                System.out.println("Pilihan tidak tersedia");
        }

        input.close();
    }
}