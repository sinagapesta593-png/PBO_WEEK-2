/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package galacticlibrary.models;

/**
 *
 * @author Apostel M Simatupang
 */
import galacticlibrary.models.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Header Identitas
        String nim = "41425010";
        String nama = "Apostel Mangara Simatupang";

        System.out.println("=== UTS PBO Galactic Library System ===");
        System.out.println("NIM: " + nim + " | Nama: " + nama);
        System.out.println();

        // PART 1: Input & Array
        System.out.println("--- Part 1: Input & Array ---");
        System.out.print("Masukkan jumlah koleksi: ");
        int n = Integer.parseInt(scanner.nextLine());

        String[] juduls = new String[n];
        String[] penulises = new String[n];
        double[] hargas = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Input Koleksi ke-" + (i + 1));
            System.out.print("Judul: ");
            juduls[i] = scanner.nextLine();
            System.out.print("Penulis: ");
            penulises[i] = scanner.nextLine();
            
            while (true) {
                try {
                    System.out.print("Harga: ");
                    double h = Double.parseDouble(scanner.nextLine());
                    if (h < 0) {
                        throw new InvalidDataException("Harga tidak boleh negatif!");
                    }
                    hargas[i] = h;
                    break;
                } catch (InvalidDataException e) {
                    System.out.println("Error: " + e.getMessage());
                } catch (NumberFormatException e) {
                    System.out.println("Error: Input harus angka!");
                }
            }
        }

        System.out.println("\nDaftar Koleksi (array sederhana):");
        for (int i = 0; i < n; i++) {
            System.out.printf("%d. %s | %s | %.0f%n", (i + 1), juduls[i], penulises[i], hargas[i]);
        }
        System.out.println();

        // PART 2: Class & Object
        System.out.println("--- Part 2: Class & Object ---");
        Koleksi[] daftarKoleksi = new Koleksi[n];
        System.out.println("Daftar Koleksi (objek Koleksi):");
        for (int i = 0; i < n; i++) {
            try {
                daftarKoleksi[i] = new Koleksi(juduls[i], penulises[i], hargas[i]);
                System.out.print((i + 1) + ". ");
                daftarKoleksi[i].displayInfo();
            } catch (InvalidDataException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println();

        // PART 3: Inheritance & Encapsulation
        System.out.println("--- Part 3: Inheritance & Encapsulation ---");
        KoleksiCetak cetak1 = null;
        KoleksiDigital digital1 = null;

        try {
            cetak1 = new KoleksiCetak(juduls[0], penulises[0], hargas[0], 320, 500);
            System.out.println("Detail KoleksiCetak:");
            System.out.printf("Judul %s; Halaman=%d; Berat=%.0fg%n", 
                cetak1.getJudul(), cetak1.getJumlahHalaman(), cetak1.getBeratGram());
        } catch (Exception e) {
            System.out.println("Error pada KoleksiCetak: " + e.getMessage());
        }

        if (n > 1) {
            try {
                digital1 = new KoleksiDigital(juduls[1], penulises[1], hargas[1], 5, "pdf");
                System.out.println("Detail KoleksiDigital:");
                System.out.printf("Judul %s; Ukuran=%.0fMB; Format=%s%n", 
                    digital1.getJudul(), digital1.getUkuranFileMB(), digital1.getFormatFile());
            } catch (Exception e) {
                System.out.println("Error pada KoleksiDigital: " + e.getMessage());
            }
        }
        System.out.println();

        // PART 4: Polymorphism Demo
        System.out.println("--- Part 4: Polymorphism Demo ---");
        ItemPerpustakaan[] items = new ItemPerpustakaan[2];
        items[0] = cetak1;
        items[1] = digital1;

        for (int i = 0; i < items.length; i++) {
            if (items[i] != null) {
                System.out.println("Item " + (i + 1) + ": " + items[i].getClass().getSimpleName());
            }
        }
        for (ItemPerpustakaan item : items) {
            if (item != null) {
                item.infoItem();
            }
        }
        System.out.println();

        // PART 5: Exception Handling Demo
        System.out.println("--- Part 5: Exception Handling ---");
        System.out.println("Simulasi validasi input data:");

        // Validasi Harga
        while (true) {
            try {
                System.out.print("Input harga: ");
                double h = Double.parseDouble(scanner.nextLine());
                if (h < 0) {
                    throw new InvalidDataException("Harga tidak boleh negatif!");
                }
                System.out.println("Data valid.");
                break;
            } catch (InvalidDataException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error: Masukkan angka valid!");
            }
        }

        // Validasi Halaman
        while (true) {
            try {
                System.out.print("Input halaman: ");
                int hal = Integer.parseInt(scanner.nextLine());
                if (hal <= 0) {
                    throw new InvalidDataException("Jumlah halaman harus lebih dari 0!");
                }
                System.out.println("Data valid.");
                break;
            } catch (InvalidDataException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error: Masukkan angka valid!");
            }
        }

        // Validasi Format File
        while (true) {
            try {
                System.out.print("Input format file: ");
                String fmt = scanner.nextLine();
                if (fmt.trim().isEmpty()) {
                    throw new InvalidDataException("Format file tidak boleh kosong!");
                }
                System.out.println("Data valid.");
                break;
            } catch (InvalidDataException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("Semua data berhasil disimpan tanpa error kritis.");
        System.out.println("=== End of Program ===");
        
        scanner.close();
    }
}
