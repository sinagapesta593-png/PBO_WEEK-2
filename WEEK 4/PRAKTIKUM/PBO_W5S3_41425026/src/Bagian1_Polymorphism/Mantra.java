/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bagian1_Polymorphism;

/**
 *
 * @author ADVAN
 */
import java.util.*;

public class Mantra {

    // Method ucapkan dengan satu parameter
    public void ucapkan(String namaMantra) {
        System.out.println("Mengucapkan mantra: " + namaMantra);
    }

    // Overload method ucapkan dengan dua parameter
    public void ucapkan(String namaMantra, int kekuatan) {
        System.out.println("Mengucapkan mantra: " + namaMantra
                + " dengan kekuatan " + kekuatan);

        if (kekuatan > 10) {
            System.out.println("Efek: Lawan terlempar!");
        } else {
            System.out.println("Efek: Senjata terlepas.");
        }
    }

    // Overload method ucapkan dengan tiga parameter
    public void ucapkan(String namaMantra, int kekuatan, String target) {
        System.out.println("Mengucapkan mantra: " + namaMantra
                + " dengan kekuatan " + kekuatan + " pada " + target);

        if (kekuatan > 10) {
            System.out.println("Efek: " + target + " terlempar!");
        } else {
            System.out.println("Efek: Senjata " + target + " terlepas.");
        }
    }

    public static void main(String[] args) {

        Mantra mantra = new Mantra();

        mantra.ucapkan("Expelliarmus");
        mantra.ucapkan("Expelliarmus", 5);
        mantra.ucapkan("Expelliarmus", 15, "Voldemort");
    }
}
/* 1. Apa yang terjadi jika kita menghapus salah satu method overloading? (Misal: 2 parameter)
 *    JAWABAN: Terjadi ERROR KOMPILASI (compile-time error) saat memanggil method tersebut, 
 *    karena Java tidak menemukan tanda tangan method (method signature) yang cocok dengan 
 *    argumen yang dikirimkan.
 * 
 * 2. Bisakah kita membuat method overloading dengan urutan parameter yang berbeda?
 *    JAWABAN: BISA. Dalam Java, method overloading ditentukan oleh method signature. 
 *    Mengubah urutan tipe parameter (misal: int dahulu baru String) membuat signature 
 *    menjadi unik dan valid.
*/