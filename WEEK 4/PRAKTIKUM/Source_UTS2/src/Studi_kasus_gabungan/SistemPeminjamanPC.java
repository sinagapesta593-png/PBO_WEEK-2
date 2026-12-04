/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Studi_kasus_gabungan;

/**
 *
 * @author Apostel M Simatupang
 */
import java.util.Scanner;

// Parent class
class Perangkat {
    protected String nama;

    Perangkat(String nama) {
        this.nama = nama;
    }

    void tampilkanInfo() {
        System.out.println("Perangkat: " + nama);
    }
}

// Child class
class PC extends Perangkat {
    private boolean dipinjam;

    PC(String nama) {
        super(nama);
        dipinjam = false;
    }

    // Overriding method dari parent class
    @Override
    void tampilkanInfo() {
        System.out.println("Nama PC: " + nama);
        System.out.println("Status: " + (dipinjam ? "Dipinjam" : "Tersedia"));
    }

    void pinjam() {
        if (!dipinjam) {
            dipinjam = true;
            System.out.println(nama + " berhasil dipinjam");
        } else {
            System.out.println(nama + " sedang dipinjam");
        }
    }

    void kembalikan() {
        if (dipinjam) {
            dipinjam = false;
            System.out.println(nama + " berhasil dikembalikan");
        } else {
            System.out.println(nama + " belum dipinjam");
        }
    }
}

public class SistemPeminjamanPC {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        PC pc = new PC("PC-01");
        int pilihan;

        do {
            System.out.println("\n=== SISTEM PEMINJAMAN PC ===");
            System.out.println("1. Lihat status PC");
            System.out.println("2. Pinjam PC");
            System.out.println("3. Kembalikan PC");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");

            try {
                pilihan = input.nextInt();

                switch (pilihan) {
                    case 1:
                        pc.tampilkanInfo();
                        break;
                    case 2:
                        pc.pinjam();
                        break;
                    case 3:
                        pc.kembalikan();
                        break;
                    case 0:
                        System.out.println("Program selesai");
                        break;
                    default:
                        System.out.println("Pilihan tidak tersedia");
                }
            } catch (Exception e) {
                System.out.println("Masukkan angka yang benar");
                input.nextLine();
                pilihan = -1;
            }

        } while (pilihan != 0);

        input.close();
    }
}
