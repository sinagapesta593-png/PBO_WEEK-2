/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w7s02_41425028;

/**
 *
 * @author ADVAN
 */
public class HandlingException {
       public static void main(String[] args) {
        try {
            System.out.println(3 / 0);
        } catch (ArithmeticException ex) {
            System.out.println("Error: " + ex);
        }
    }

}
//Analisis & Jawaban:

// a. Ganti ex dengan ex.getMessage() dan ex.getStackTrace(). Coba juga untuk 
//    mengeksekusi statement ex.printStackTrace() dan lihat apa hasilnya. 
// jawaban:
// 1. ex.getMessage() hanya mencetak pesan detail dari exception (misalnya: / by zero).
// 2. ex.getStackTrace() mengembalikan array elemen stack trace (biasanya dicetak dengan printStackTrace()).
// 3. ex.printStackTrace() mencetak jejak lengkap error dari baris ke baris di konsol secara detail.

// b. Jika ArithmeticException diganti dengan Exception (superclass dari semua exception), 
//    program tetap berjalan normal. Karena ArithmeticException adalah turunan dari Exception, 
//    blok catch tetap dapat menangkap error tersebut secara polimorfik.