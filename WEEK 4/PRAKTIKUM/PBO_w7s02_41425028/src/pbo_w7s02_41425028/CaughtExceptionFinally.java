/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w7s02_41425028;

/**
 *
 * @author ADVAN
 */
public class CaughtExceptionFinally {
    public static void main (String args[]){
        int n = args.length;
        try {
            if (n > 0) {
                System.out.println(3 / n);
                System.out.println("This won't be executed");
            }else {
                System.out.println("This will be executed if "
                           + "arguments is not zero");
            }
        }catch (Exception e ){
            System.out.println("Catching exception : "+ e);
        }finally {
            System.out.println("After trying or catching...");
            
        }
    }
}


//Analisis & Jawaban:
// a. Tanpa arguments (n = 0): Terjadi pembagian 3 / 0 -> ditangkap oleh catch -> blok finally tetap dieksekusi.
// output:
//       run:
//       Catching exception : java.lang.ArithmeticException: / by zero
//       After trying or catching...
// b. Dengan arguments (n > 0): Blok try berjalan sukses tanpa error -> blok catch dilewati -> blok finally tetap dieksekusi.
// output:
//       run:
//       This will be executed if arguments is not zero
//       After trying or catching...       
// c. Kesimpulan: Blok finally pasti selalu dieksekusi dalam kondisi apapun (baik terjadi exception maupun tidak terjadi exception).