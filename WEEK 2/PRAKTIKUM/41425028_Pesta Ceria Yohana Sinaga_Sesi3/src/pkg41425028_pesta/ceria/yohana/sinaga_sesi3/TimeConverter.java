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
public class TimeConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Konverter Waktu ===");
        System.out.println("1. Detik ke HH:MM:SS");
        System.out.println("2. HH:MM:SS ke detik");
        System.out.print("Pilihan: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // Membersihkan buffer newline
        
        if (choice == 1) {
            // Konversi Detik ke format HH:MM:SS
            System.out.print("Masukkan jumlah detik: ");
            int totalSeconds = scanner.nextInt();
            
            int hours = totalSeconds / 3600;
            int remainingSeconds = totalSeconds % 3600;
            int minutes = remainingSeconds / 60;
            int seconds = remainingSeconds % 60;
            
            // Format output ke 2 digit (misal: 01:01:05)
            String formattedTime = String.format("%02d:%02d:%02d", hours, minutes, seconds);
            System.out.println("Hasil: " + formattedTime);
            
        } else if (choice == 2) {
            // Konversi format HH:MM:SS ke Total Detik
            System.out.print("Masukkan waktu (HH:MM:SS): ");
            String timeStr = scanner.nextLine();
            
            // Memisah string berdasarkan karakter ':'
            String[] parts = timeStr.split(":");
            
            if (parts.length == 3) {
                int hours = Integer.parseInt(parts[0]);
                int minutes = Integer.parseInt(parts[1]);
                int seconds = Integer.parseInt(parts[2]);
                
                int totalSeconds = (hours * 3600) + (minutes * 60) + seconds;
                System.out.println("Hasil: " + totalSeconds + " detik");
            } else {
                System.out.println("Format waktu tidak valid! Gunakan format HH:MM:SS.");
            }
            
        } else {
            System.out.println("Pilihan tidak valid!");
        }
        
        scanner.close();
    }
}

