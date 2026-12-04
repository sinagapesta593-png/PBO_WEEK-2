/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package galacticlibrary.models;

/**
 *
 * @author Apostel M Simatupang
 */
 

public class Koleksi extends ItemPerpustakaan {
    private String judul;
    private String penulis;
    private double harga;

    // Constructor standar
    public Koleksi(String judul, String penulis, double harga) throws InvalidDataException {
        setJudul(judul);
        setPenulis(penulis);
        setHarga(harga);
    }

    // Constructor Overloading (Polymorphism)
    public Koleksi(String judul, String penulis) throws InvalidDataException {
        this(judul, penulis, 0.0);
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) throws InvalidDataException {
        if (harga < 0) {
            throw new InvalidDataException("Harga tidak boleh negatif!");
        }
        this.harga = harga;
    }

    public void displayInfo() {
        System.out.printf("Koleksi{judul='%s', penulis='%s', harga=%.0f}%n", judul, penulis, harga);
    }

    @Override
    public void infoItem() {
        System.out.println(judul + " | Penulis: " + penulis + " | Harga: " + (long)harga);
    }
}