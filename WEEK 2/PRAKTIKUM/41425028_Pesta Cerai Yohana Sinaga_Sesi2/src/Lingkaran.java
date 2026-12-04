
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADVAN
 */

/*
NIM: 41425028
Nama: Pesta Ceria Yohana Sinaga
PRODI: D4 TRPL
*/
public class Lingkaran {
    public static void main (String [] args){
        Scanner input  = new Scanner(System.in);
        final double  PI = 3.14;
        System.out.print("Masukkan jari-jari; ");
        double r = input.nextDouble();
        
        if(r < 0) {
            System .out.println("Error : jari-jari: ");
        }else {
            double luas = PI * r * r;
            double keliling = 2 * PI * r;

            System.out.println("Luas: " + luas);
            System.out.println("Keliling: " + keliling);
        }
    }
        
}
