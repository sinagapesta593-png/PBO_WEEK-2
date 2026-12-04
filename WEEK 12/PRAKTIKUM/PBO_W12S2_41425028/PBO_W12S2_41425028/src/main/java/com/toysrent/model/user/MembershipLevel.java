/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent.model.user;

/**
 *
 * @author ADVAN
 */
public class MembershipLevel {
    private String namaLevel;
    private int minimumPoin;
    private String deskripsi;

    public MembershipLevel(String namaLevel, int minimumPoin, String deskripsi) {
        this.namaLevel = namaLevel;
        this.minimumPoin = minimumPoin;
        this.deskripsi = deskripsi;
    }

    public String getNamaLevel() {
        return namaLevel;
    }

    public int getMinimumPoin() {
        return minimumPoin;
    }

    /**
     * Memungkinkan manajemen memperbarui batas minimum poin level kapan saja.
     */
    public void setMinimumPoin(int minimumPoin) {
        this.minimumPoin = minimumPoin;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public boolean isEligible(int poinAnggota) {
        return poinAnggota >= this.minimumPoin;
    }

    @Override
    public String toString() {
        return String.format("%s (min %d poin): %s", namaLevel, minimumPoin, deskripsi);
    }
}
