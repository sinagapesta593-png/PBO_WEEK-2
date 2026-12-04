/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w7s02_41425028;

/**
 *
 * @author ADVAN
 */
public class UncaughtException {
    public static void main(String[] args) {
        System.out.println(3 / 0);
    }
}

//Analisis & Jawaban:
//  a. Ketika program dieksekusi, terjadi kesalahan pembagian dengan angka nol (/ by zero) 
//di dalam method main karena tidak ada mekanisme penanganan exception (try-catch). 
//Java akan menghentikan eksekusi program secara paksa (abrupt termination).

//  b. Output: Menghasilkan stack trace error bawaan Java:
//Exception in thread "main" java.lang.ArithmeticException: / by zero
	//at pbo_w7s02_41425028.UncaughtException.main(UncaughtException.java:13)
//C:\Users\ADVAN\AppData\Local\NetBeans\Cache\24\executor-snippets\run.xml:111: The following error occurred while executing this line:
//C:\Users\ADVAN\AppData\Local\NetBeans\Cache\24\executor-snippets\run.xml:68: Java returned: 1
//BUILD FAILED (total time: 0 seconds)
