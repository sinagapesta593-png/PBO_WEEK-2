/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Inventaris_Barang;

/**
 *
 * @author Apostel M Simatupang
 */
// Class inventaris menyimpan data barang
public class Inventaris {
    private String namaBarang;
    private int stok;

    public Inventaris(String namaBarang, int stok) {
        this.namaBarang = namaBarang;
        this.stok = stok;
    }

    // Getter untuk membaca nama barang
    public String getNamaBarang() {
        return namaBarang;
    }

    // Getter untuk membaca stok
    public int getStok() {
        return stok;
    }

    // Setter dengan validasi
    public void setStok(int stok) {
        if (stok >= 0) {
            this.stok = stok;
        } else {
            System.out.println("Stok tidak boleh negatif");
        }
    }
}
