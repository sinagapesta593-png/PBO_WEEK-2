/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w7s02_41425028;

/**
 *
 * @author ADVAN
 */
public class ThrowsDemo {
    static void throwOne() throws IllegalAccessException {
        System.out.println("I'm throwing a non Runtime exception that I don't handle");
        System.out.println("Without specifying in method declaration");
        throw new IllegalAccessException("demo");
    }

    public static void main(String[] args) {
        try {
            throwOne();
        } catch (IllegalAccessException e) {
            System.out.println("Caught " + e);
        }
    }
}

//Analisis & Jawaban no 8:

// a. Jika dieksekusi dengan IllegalAccessException: Terjadi Compile Error karena IllegalAccessException adalah Checked Exception (bukan RuntimeException), 
//    sehingga wajib dideklarasikan menggunakan throws pada deklarasi method atau dibungkus dalam blok try-catch.

// b. Jika diganti ArithmeticException: Program dapat dikompilasi dan berjalan karena ArithmeticException adalah Unchecked Exception (tidak wajib dideklarasikan secara eksplisit).

//Analisis & Jawaban no 9:
// 1. Exception Handling adalah mekanisme di Java untuk menangani kesalahan (error)
//    saat program berjalan (runtime) agar program tidak berhenti secara mendadak (crash).
// 2. Blok 'try' digunakan untuk mengurung kode yang berisiko memicu exception.
// 3. Blok 'catch' berfungsi untuk menangkap dan menangani jenis exception tertentu.
// 4. Blok 'finally' selalu dieksekusi baik terjadi exception maupun tidak.
// 5. Keyword 'throw' digunakan untuk memicu/melempar exception secara manual.
// 6. Keyword 'throws' diletakkan di header method untuk mendeklarasikan bahwa method
//    tersebut dapat melempar Checked Exception yang harus ditangani oleh pemanggilnya.