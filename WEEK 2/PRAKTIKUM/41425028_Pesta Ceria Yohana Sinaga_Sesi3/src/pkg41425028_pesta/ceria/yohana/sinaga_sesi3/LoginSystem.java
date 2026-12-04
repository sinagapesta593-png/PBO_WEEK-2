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
public class LoginSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Data login yang valid untuk pengujian
        final String VALID_USERNAME = "admin";
        final String VALID_PASSWORD = "password123";
        
        int maxAttempts = 3;
        boolean isLoggedIn = false;
        
        System.out.println("=== Sistem Login ===");
        
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            System.out.println("Percobaan " + attempt + ":");
            
            System.out.print("Username: ");
            String username = scanner.nextLine();
            
            System.out.print("Password: ");
            String password = scanner.nextLine();
            
            // Validasi format Username (5-10 karakter)
            if (username.length() < 5 || username.length() > 10) {
                System.out.println("Login gagal! Username harus antara 5-10 karakter.\n");
                continue;
            }
            
            // Validasi format Password (minimal 8 karakter dan mengandung angka)
            boolean hasDigit = false;
            for (char c : password.toCharArray()) {
                if (Character.isDigit(c)) {
                    hasDigit = true;
                    break;
                }
            }
            
            if (password.length() < 8 || !hasDigit) {
                System.out.println("Login gagal! Password harus minimal 8 karakter dan mengandung angka.\n");
                continue;
            }
            
            // Validasi kecocokan username dan password
            if (username.equals(VALID_USERNAME) && password.equals(VALID_PASSWORD)) {
                System.out.println("Login berhasil!");
                isLoggedIn = true;
                break; // Keluar dari loop jika login berhasil
            } else {
                System.out.println("Login gagal! Password salah.\n");
            }
        }
        
        // Jika gagal dalam 3 kali percobaan
        if (!isLoggedIn) {
            System.out.println("Akun terkunci! Terlalu banyak percobaan gagal.");
        }
        
        scanner.close();
    }
}
    

