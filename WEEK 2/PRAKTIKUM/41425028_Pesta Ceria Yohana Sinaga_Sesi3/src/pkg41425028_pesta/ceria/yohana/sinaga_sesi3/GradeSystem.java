/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg41425028_pesta.ceria.yohana.sinaga_sesi3;

import java.util.Scanner;

/**
 *
 * @author ADVAN
 */

/*
NIM: 41425028
Nama: Pesta Ceria Yohana Sinaga 
PRODI:D4 TRPL
*/
public class GradeSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double [] grades= new double [5];
        double total = 0;
        
        for (int i = 0; i < 5; i++){
            System.out.print("Masukan nilai ke-" + (i+1)+ ":");
            grades[i] = scanner.nextDouble();
            total += grades[i];
        }
            
            double average = total / 5;
            System.out.println("Rata-rata nilai: " + average);
            
            char grade;
            if(average >=85)grade  ='A';
            else if (average >=70)grade  ='B';
            else if (average >=60)grade  ='C';
            else if (average >=50)grade  ='D';
            else grade ='E';
            
            System.out.println("Grade: " + grade);
            
            double max = grades[0];
            double min = grades[0];
            
            for(int i = 1; i < 5; i++){
                if(grades[i] > max) max =grades[i];
                if(grades[i] < min) min =grades[i];
            }
            
            System.out.println("Nilai tertinggi: " + max);
            System.out.print("Nilai terrendah : " + min);
        
    }
}
