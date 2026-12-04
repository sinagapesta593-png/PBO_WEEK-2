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
public class ShoppingCart {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Menggunakan array dengan kapasitas maksimal 100 item
        String[] items = new String[100];
        int itemCount = 0; // Menandai jumlah item yang tersimpan
        
        int choice = 0;
        
        while (choice != 5) {
            System.out.println("\n=== Daftar Belanja ===");
            System.out.println("1. Tambah item");
            System.out.println("2. Hapus item");
            System.out.println("3. Tampilkan semua item");
            System.out.println("4. Cari item");
            System.out.println("5. Keluar");
            System.out.print("Pilihan: ");
            
            choice = scanner.nextInt();
            scanner.nextLine(); // Membersihkan buffer newline
            
            switch (choice) {
                case 1:
                    // Tambah item ke dalam array
                    if (itemCount < items.length) {
                        System.out.print("Masukkan item: ");
                        String newItem = scanner.nextLine();
                        items[itemCount] = newItem;
                        itemCount++;
                        System.out.println(newItem + " berhasil ditambahkan!");
                    } else {
                        System.out.println("Daftar belanja sudah penuh!");
                    }
                    break;
                    
                case 2:
                    // Hapus item berdasarkan posisi (index 1-based)
                    if (itemCount == 0) {
                        System.out.println("Daftar belanja kosong.");
                    } else {
                        System.out.print("Hapus item pada posisi: ");
                        int pos = scanner.nextInt();
                        scanner.nextLine();
                        
                        if (pos >= 1 && pos <= itemCount) {
                            String removedItem = items[pos - 1];
                            // Pergeseran elemen array ke kiri untuk mengisi posisi yang dihapus
                            for (int i = pos - 1; i < itemCount - 1; i++) {
                                items[i] = items[i + 1];
                            }
                            items[itemCount - 1] = null; // Kosongkan elemen terakhir
                            itemCount--;
                            System.out.println(removedItem + " berhasil dihapus!");
                        } else {
                            System.out.println("Posisi tidak valid!");
                        }
                    }
                    break;
                    
                case 3:
                    // Tampilkan semua item
                    if (itemCount == 0) {
                        System.out.println("Daftar belanja kosong.");
                    } else {
                        System.out.println("Daftar belanja:");
                        for (int i = 0; i < itemCount; i++) {
                            System.out.println((i + 1) + ". " + items[i]);
                        }
                    }
                    break;
                    
                case 4:
                    // Cari posisi item dalam array
                    System.out.print("Cari item: ");
                    String searchItem = scanner.nextLine();
                    boolean found = false;
                    
                    for (int i = 0; i < itemCount; i++) {
                        if (items[i].equalsIgnoreCase(searchItem)) {
                            System.out.println(items[i] + " ditemukan pada posisi " + (i + 1));
                            found = true;
                            break;
                        }
                    }
                    
                    if (!found) {
                        System.out.println(searchItem + " tidak ditemukan dalam daftar.");
                    }
                    break;
                    
                case 5:
                    System.out.println("Terima kasih!");
                    break;
                    
                default:
                    System.out.println("Pilihan tidak valid!");
                    break;
            }
        }
        
        scanner.close();
    }
}
    

