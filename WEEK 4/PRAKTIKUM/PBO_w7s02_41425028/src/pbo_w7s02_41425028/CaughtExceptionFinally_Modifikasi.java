/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w7s02_41425028;

/**
 *
 * @author ADVAN
 */
public class CaughtExceptionFinally_Modifikasi {
    public static void main (String args[]){
        int n = args.length;
        try {
            if (n == 0) {
                System.out.println(3 / n);
                System.out.println("This won't be executed");
            }else {
                System.out.println("This will be executed if "
                           + "arguments is not zero");
            }
        }catch (NullPointerException e ){
            System.out.println("Catching exception : "+ e);
        }finally {
            System.out.println("After trying or catching...");
            
        }
    }
}

 //Analisis & Jawaban:
    
    // 1. Jika Exception diganti dengan NullPointerException, 
    //    ketika program dijalankan tanpa argumen (menghasilkan ArithmeticException), 
    //    error tersebut tidak akan tertangkap oleh blok catch karena tipe exception tidak cocok.


    //2. Hasil: Program akan crash dan mengeluarkan uncaught exception, 
    //   namun blok finally tetap akan dijalankan sebelum program berhenti. 
    //   Jika sebuah exception tidak memiliki catch block yang cocok, 
    //   maka exception tersebut akan diteruskan ke caller di atasnya atau menghentikan program.