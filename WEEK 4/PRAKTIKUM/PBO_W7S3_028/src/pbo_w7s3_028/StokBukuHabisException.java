/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w7s3_028;

/**
 *
 * @author ADVAN
 */
public class StokBukuHabisException extends Exception { // Membuat exception sendiri

    public StokBukuHabisException(String pesan) { // Constructor menerima pesan kesalahan
        super(pesan); // Mengirim pesan ke constructor class Exception
    } // Mengakhiri constructor

} // Mengakhiri class StokBukuHabisException
