/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w7s02_41425028;

/**
 *
 * @author ADVAN
 */
public class MultipleCatch {
     public static void main(String args[]) {
        int n = args.length;
        int a = 1;
        int c[] = new int[1];
        try {
            if (n == 0)
            a = a/(a-1);
            else
            c[21]=5;
        } catch (ArithmeticException e) {
            System.out.println("Ups, seem out we have an Arithmetic "
                + "Exception here...");
        } catch (Exception e) {
            System.out.println("Let the other exception handler here...");
        }
    }   
}

// soal 5 a
// a. Coba eksekusi program tanpa arguments. Catch statement mana yang dieksekusi?
// Jawaban: Yang dieksekusi adalah blok catch (ArithmeticException e).
// Alasan: Karena saat tanpa argumen (n == 0), kode menjalankan a = a / (a - 1) 
//         yang menghasilkan pembagian dengan nol ($1 / 0$). Error ini bertipe ArithmeticException, sehingga langsung cocok dengan blok catch pertama.   
