/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Notifikasi;

/**
 *
 * @author Apostel M Simatupang
 */
// Implementasi notifikasi melalui SMS
public class NotifikasiSMS implements Notifikasi {

    @Override
    public void kirimPesan(String pesan) {
        System.out.println("SMS terkirim: " + pesan);
    }
}
