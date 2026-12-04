/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w7s02_41425028;

/**
 *
 * @author ADVAN
 */
public class ReThrowExc {
    static void demoThrow() {
        try {
            System.out.println("I'm throwing an exception from demoThrow method");
            throw new NullPointerException("demo");
        } catch (NullPointerException e) {
            System.out.println("I'm catching the exception [" + e + "]");
            System.out.println("But I'll throw it again...\n");
            throw e;
        }
    }

    public static void main(String[] args) {
        try {
            demoThrow();
        } catch (NullPointerException e) {
            System.out.println("I'm catching the exception [" + e + "]\n thrown from demoThrow method");
        }
    }  
}

// Analisis & Jawaban:

// a. Jika tidak dilempar ulang (rethrown): Exception hanya akan berhenti sampai tertangkap di dalam method demoThrow() saja dan tidak akan tertangkap lagi oleh fungsi main.

// b. Kesimpulan: Mekanisme re-throwing memungkinkan kita untuk menangkap exception di sebuah method untuk melakukan penanganan awal (logging/cleaning), 
//                lalu melemparkannya kembali ke pemanggil method (caller) agar bisa ditangani lebih lanjut di tingkat yang lebih tinggi.