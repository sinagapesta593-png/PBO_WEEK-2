/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent.model.order;

/**
 *
 * @author ADVAN
 */
public class StatusMaster {
    private final String kodeStatus;
    private String namaStatus;
    private String deskripsi;
    private final String tipeStatus; // PEMESANAN atau BARANG_PESANAN

    public StatusMaster(String kodeStatus, String namaStatus, String deskripsi, String tipeStatus) {
        this.kodeStatus = kodeStatus;
        this.namaStatus = namaStatus;
        this.deskripsi = deskripsi;
        this.tipeStatus = tipeStatus;
    }

    public String getKodeStatus() {
        return kodeStatus;
    }

    public String getNamaStatus() {
        return namaStatus;
    }

    public void setNamaStatus(String namaStatus) {
        this.namaStatus = namaStatus;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getTipeStatus() {
        return tipeStatus;
    }

    @Override
    public String toString() {
        return String.format("%s (%s)", namaStatus, deskripsi);
    }
}