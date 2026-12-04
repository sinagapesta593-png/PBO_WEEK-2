/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas;

/**
 *
 * @author ADVAN
 */

class MahasiswaAktif extends Mahasiswa {
    int semester;

    void belajar() {
        System.out.println(nama + " sedang belajar di semester " + semester);
    }
}

public class Main2 {
    public static void main(String[] args) {
        MahasiswaAktif mhs = new MahasiswaAktif();

        mhs.nama = "Dina";
        mhs.nim = "123456";
        mhs.semester = 5;

        System.out.println("Nama: " + mhs.nama);
        System.out.println("NIM: " + mhs.nim);
        mhs.belajar();
    }
}
