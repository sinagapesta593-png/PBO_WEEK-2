/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Pegawai;

/**
 *
 * @author Apostel M Simatupang
 */
// Menjalankan perhitungan gaji kedua jenis pegawai
public class MainPegawai {
    public static void main(String[] args) {
        Pegawai p1 = new PegawaiTetap("Andi", 5000000);
        Pegawai p2 = new PegawaiHarian("Budi", 20, 150000);

        System.out.println("Gaji Andi: Rp" + p1.hitungGaji());
        System.out.println("Gaji Budi: Rp" + p2.hitungGaji());
    }
}