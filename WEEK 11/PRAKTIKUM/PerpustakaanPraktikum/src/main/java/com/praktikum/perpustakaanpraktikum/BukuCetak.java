/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.praktikum.perpustakaanpraktikum;

/**
 *
 * @author ADVAN
 */
public class BukuCetak extends Buku {

    public BukuCetak(String judul, int stok) {
        super(judul, stok);
    }

    @Override
    public int hitungDenda(int hariTerlambat) {
        if (hariTerlambat < 0) {
            throw new IllegalArgumentException("Hari terlambat tidak boleh negatif");
        }
        return hariTerlambat * 3000;
    }
}
