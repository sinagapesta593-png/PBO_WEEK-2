/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg41425028_pesta.ceria.yohana.sinaga_sesi3;

import java.util.Scanner;

/**
 *
 * @author ADVAN
 */
public class CreditCardValidator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Meminta input nomor kartu dari pengguna
        System.out.print("Masukkan nomor kartu: ");
        String cardNumber = scanner.nextLine().trim();
        
        // Membersihkan tanda hubung (-) dari nomor kartu untuk mempermudah pemeriksaan digit
        String rawNumber = cardNumber.replace("-", "");
        
        // 1. Memeriksa apakah format pemisah (tanda hubung) sesuai, yaitu setiap 4 digit (jika menggunakan tanda hubung)
        if (cardNumber.contains("-")) {
            // Format bertanda hubung harus dalam pola: XXXX-XXXX-XXXX-XXXX
            String[] blocks = cardNumber.split("-");
            if (blocks.length != 4 || !cardNumber.matches("^(\\d{4}-){3}\\d{4}$")) {
                System.out.println("Nomor kartu tidak valid!");
                System.out.println("Format tanda hubung harus tepat setiap 4 digit (XXXX-XXXX-XXXX-XXXX).");
                scanner.close();
                return;
            }
        }
        
        // 2. Validasi digit: Harus hanya berisi angka setelah tanda hubung dihilangkan
        if (!rawNumber.matches("\\d+")) {
            System.out.println("Nomor kartu tidak valid!");
            System.out.println("Hanya boleh berisi angka dan tanda hubung.");
            scanner.close();
            return;
        }
        
        // 3. Validasi panjang: Harus tepat 16 digit angka
        if (rawNumber.length() != 16) {
            System.out.println("Nomor kartu tidak valid!");
            System.out.println("Harus berjumlah 16 digit angka.");
            scanner.close();
            return;
        }
        
        // 4. Validasi digit pertama: Harus dimulai dengan angka 4, 5, atau 6
        char firstDigit = rawNumber.charAt(0);
        if (firstDigit != '4' && firstDigit != '5' && firstDigit != '6') {
            System.out.println("Nomor kartu tidak valid!");
            System.out.println("Harus dimulai dengan 4, 5, atau 6.");
            scanner.close();
            return;
        }
        
        // Jika semua kondisi terpenuhi
        System.out.println("Nomor kartu valid.");
        
        scanner.close();
    }
    
}
