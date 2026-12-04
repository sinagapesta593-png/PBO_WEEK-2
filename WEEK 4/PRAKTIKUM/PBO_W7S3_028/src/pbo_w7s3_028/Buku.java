/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w7s3_028;

/**
 *
 * @author ADVAN
 */
public class Buku {
    private String judul; // Menyimpan judul buku
    private int stok; // Menyimpan jumlah stok buku

    public Buku(String judul, int stok) { // Constructor untuk mengisi data awal
        this.judul = judul; // Mengisi atribut judul
        this.stok = stok; // Mengisi atribut stok
    } // Mengakhiri constructor

    public String getJudul() { // Method untuk mengambil judul buku
        return judul; // Mengembalikan nilai judul
    } // Mengakhiri method getJudul

    public int getStok() { // Method untuk mengambil jumlah stok
        return stok; // Mengembalikan nilai stok
    } // Mengakhiri method getStok

    public void kurangiStok() { // Method untuk mengurangi stok buku
        stok--; // Mengurangi stok sebanyak satu buku
    } // Mengakhiri method kurangiStok
}
