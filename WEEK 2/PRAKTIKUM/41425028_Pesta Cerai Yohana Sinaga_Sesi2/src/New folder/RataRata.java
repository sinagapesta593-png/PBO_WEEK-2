
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADVAN
 */
public class RataRata {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai 1: ");
        double n1 = input.nextDouble();
        System.out.print("Masukkan nilai 2: ");
        double n2 = input.nextDouble();
        System.out.print("Masukkan nilai 3: ");
        double n3 = input.nextDouble();

        // Hitung rata-rata
        double rataRata = (n1 + n2 + n3) / 3;

        // Cetak hasil dengan format 2 angka di belakang koma
        System.out.printf("Rata-rata: %.2f\n", rataRata);
    }
    
}
