
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADVAN
 */
public class CekGanjilGenap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input bilangan
        System.out.print("Masukkan bilangan: ");
        int bilangan = input.nextInt();

        // Pengecekan kondisi ganjil atau genap
        if (bilangan % 2 == 0) {
            System.out.println(bilangan + " adalah bilangan Genap");
        } else {
            System.out.println(bilangan + " adalah bilangan Ganjil");
        }
        
    }
    
}
