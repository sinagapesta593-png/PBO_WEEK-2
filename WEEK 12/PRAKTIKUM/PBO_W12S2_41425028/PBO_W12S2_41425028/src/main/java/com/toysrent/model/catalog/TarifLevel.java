/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent.model.catalog;

/**
 *
 * @author ADVAN
 */
public class TarifLevel {
    private final String namaLevel;
    private double persentaseRoyalti;
    private double hargaSewaPerPekan;

    public TarifLevel(String namaLevel, double persentaseRoyalti, double hargaSewaPerPekan) {
        this.namaLevel = namaLevel;
        this.persentaseRoyalti = persentaseRoyalti;
        this.hargaSewaPerPekan = hargaSewaPerPekan;
    }

    public String getNamaLevel() {
        return namaLevel;
    }

    public double getPersentaseRoyalti() {
        return persentaseRoyalti;
    }

    public void setPersentaseRoyalti(double persentaseRoyalti) {
        this.persentaseRoyalti = persentaseRoyalti;
    }

    public double getHargaSewaPerPekan() {
        return hargaSewaPerPekan;
    }

    public void setHargaSewaPerPekan(double hargaSewaPerPekan) {
        this.hargaSewaPerPekan = hargaSewaPerPekan;
    }

    @Override
    public String toString() {
        return String.format("Level %s: Royalti %.1f%%, Tarif Rp%.0f/pekan",
                namaLevel, persentaseRoyalti, hargaSewaPerPekan);
    }
}
