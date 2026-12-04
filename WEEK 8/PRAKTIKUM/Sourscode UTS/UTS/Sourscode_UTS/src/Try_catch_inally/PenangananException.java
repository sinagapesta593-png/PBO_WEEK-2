/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Try_catch_inally;

/**
 *
 * @author Apostel M Simatupang
 */
import java.util.Scanner;

// Menangani kesalahan input dan pembagian dengan nol
public class PenangananException {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Masukkan angka pertama: ");
            int a = input.nextInt();

            System.out.print("Masukkan angka kedua: ");
            int b = input.nextInt();

            int hasil = a / b;
            System.out.println("Hasil: " + hasil);

        } catch (ArithmeticException e) {
            System.out.println("Kesalahan: tidak bisa membagi dengan nol");

        } catch (Exception e) {
            System.out.println("Kesalahan: input harus berupa angka");

        } finally {
            System.out.println("Program selesai");
            input.close();
        }
    }
}
