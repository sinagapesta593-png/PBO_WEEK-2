/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package java_Class_object_constructor;

/**
 *
 * @author Apostel M Simatupang
 */
// Class untuk menyimpan data mahasiswa
class Mahasiswa {
    String nama;
    String nim;

    // Constructor dijalankan saat object dibuat
    Mahasiswa(String nama, String nim) {
        this.nama = nama;
        this.nim = nim;
    }

    // Method untuk menampilkan data
    void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
    }
}

public class MahasiswaConstructor {
    public static void main(String[] args) {
        // Membuat object dari class Mahasiswa
        Mahasiswa m1 = new Mahasiswa("Apostel", "41425010");
        Mahasiswa m2 = new Mahasiswa("Andi", "41425020");

        m1.tampilkanData();
        System.out.println();

        m2.tampilkanData();
    }
}
