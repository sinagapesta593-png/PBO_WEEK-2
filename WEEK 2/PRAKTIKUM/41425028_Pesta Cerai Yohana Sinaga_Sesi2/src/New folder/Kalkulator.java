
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
public class Kalkulator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        int a = input.nextInt();
        System.out.print("Masukkan angka kedua: ");
        int b = input.nextInt();

        System.out.println("Tambah: " + (a + b));
        System.out.println("Kurang: " + (a - b));
        System.out.println("Kali: " + (a * b));
        System.out.println("Bagi: " + ((double) a / b));
    }
}

// Praktek 2: Mengapa pembagian int perlu di-casting ke double?
// Jawaban: Karena pembagian antara dua bilangan bulat (int / int) 
//          akan menghasilkan int (bagian desimal diabaikan, misal: $12 / 5 = 2$). 
//          salah satu variabel menjadi double ((double) a / b) memaksa operasi dilakukan 
//          dalam tipe data desimal sehingga menghasilkan nilai acuan yang akurat (yaitu 2.4).  


// Praktek 2: Apa risiko jika pembagi = 0?
// Jawaban: Jika pembagi bernilai 0 pada tipe data int, Java akan melempar kesalahan sistem berupa runtime error 
//          (ArithmeticException: / by zero) yang menyebabkan program berhenti mendadak (crash). 
//          Jika pembagian menggunakan tipe double, hasilnya akan berupa Infinity.
//          
//  