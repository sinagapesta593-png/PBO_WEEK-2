/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.praktikum.perpustakaanpraktikum;

/**
 *
 * @author ADVAN
 */
public class Buku {
    private String judul;
    private int stok;

    public Buku(String judul, int stok) {
        setJudul(judul);
        setStok(stok);
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        if (judul == null || judul.trim().isEmpty()) {
            throw new IllegalArgumentException("Judul buku tidak boleh kosong");
        }
        this.judul = judul.trim();
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        if (stok < 0) {
            throw new IllegalArgumentException("Stok tidak boleh negatif");
        }
        this.stok = stok;
    }

    public void pinjamTidakAman() {
        if (stok <= 0) {
            throw new IllegalStateException("Stok buku habis");
        }
        stok = stok - 1;
    }

    public synchronized void pinjamAman() {
        if (stok <= 0) {
            throw new IllegalStateException("Stok buku habis");
        }
        stok = stok - 1;
    }

    public void kembalikan() {
        stok = stok + 1;
    }

    // Method polimorfik: denda dasar per hari
    public int hitungDenda(int hariTerlambat) {
        if (hariTerlambat < 0) {
            throw new IllegalArgumentException("Hari terlambat tidak boleh negatif");
        }
        return hariTerlambat * 2000;
    }
}