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
PRODI:D4 TRPL
*/

public class DataDiri {
    public static void main(String[] args) {
        String nama = "Andi";
        int umur = 19;
        double tinggi = 165.8;
        boolean isMahasiswa = true;

        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur + " tahun");
        System.out.println("Tinggi: " + tinggi + " cm");
        System.out.println("Status Mahasiswa: " + isMahasiswa);

        // Casting tipe data double ke int
        int tinggiBulat = (int) tinggi;
        System.out.println("Tinggi (dibulatkan): " + tinggiBulat + " cm"); 
    }
    
}

// Praktek 1: Apa perbedaan nilai asli double dengan hasil casting int?
// Jawaban :Nilai asli double menyimpan angka desimal secara presisi (misal: 165.8). 
//          Ketika di-casting ke int ((int) tinggi), sistem memotong seluruh angka 
//          di belakang koma tanpa melakukan pembulatan pembulatan matematika (menjadi 165), 
//          sehingga terjadi kehilangan data presisi (truncation).