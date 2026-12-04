
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADVAN
 */
public class Challenge {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan sebuah kata/kalimat: ");
        String teks = input.nextLine();

        // 1. Pengecekan Palindrome
        // Menghilangkan spasi dan mengubah huruf menjadi kecil agar konsisten
        String teksClean = teks.replaceAll("\\s+", "").toLowerCase();
        String balik = new StringBuilder(teksClean).reverse().toString();
        boolean isPalindrome = teksClean.equals(balik);

        // 2. Menghitung Jumlah Huruf Vokal
        int jumlahVokal = 0;
        String teksLower = teks.toLowerCase();
        for (int i = 0; i < teksLower.length(); i++) {
            char ch = teksLower.charAt(i);
            if (ch == 'a' || ch == 'i' || ch == 'u' || ch == 'e' || ch == 'o') {
                jumlahVokal++;
            }
        }

        // Output hasil
        System.out.println("Apakah Palindrome? " + (isPalindrome ? "Ya" : "Tidak"));
        System.out.println("Jumlah huruf vokal: " + jumlahVokal);
    }
}

