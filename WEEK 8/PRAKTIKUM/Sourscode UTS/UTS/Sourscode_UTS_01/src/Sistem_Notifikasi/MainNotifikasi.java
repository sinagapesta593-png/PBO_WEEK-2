/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Notifikasi;

/**
 *
 * @author Apostel M Simatupang
 */
// Program utama untuk mengirim notifikasi
public class MainNotifikasi {
    public static void main(String[] args) {
        Notifikasi n1 = new NotifikasiEmail();
        Notifikasi n2 = new NotifikasiSMS();

        n1.kirimPesan("Tugas sudah dikumpulkan");
        n2.kirimPesan("Jadwal kuliah berubah");
    }
}
