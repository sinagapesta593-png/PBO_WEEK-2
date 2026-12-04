/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Notifikasi;

/**
 *
 * @author Apostel M Simatupang
 */
// Implementasi notifikasi melalui email
public class NotifikasiEmail implements Notifikasi {

    @Override
    public void kirimPesan(String pesan) {
        System.out.println("Email terkirim: " + pesan);
    }
}
