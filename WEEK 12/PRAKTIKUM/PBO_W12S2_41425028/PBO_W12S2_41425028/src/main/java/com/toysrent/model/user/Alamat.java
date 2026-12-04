/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent.model.user;

/**
 *
 * @author ADVAN
 */
public class Alamat {
    private String namaAlamat;
    private String jalan;
    private String nomorRumah;
    private String kota;
    private String kodePos;

    public Alamat(String namaAlamat, String jalan, String nomorRumah, String kota, String kodePos) {
        this.namaAlamat = namaAlamat;
        this.jalan = jalan;
        this.nomorRumah = nomorRumah;
        this.kota = kota;
        this.kodePos = kodePos;
    }

    public String getNamaAlamat() {
        return namaAlamat;
    }

    public void setNamaAlamat(String namaAlamat) {
        this.namaAlamat = namaAlamat;
    }

    public String getJalan() {
        return jalan;
    }

    public String getNomorRumah() {
        return nomorRumah;
    }

    public String getKota() {
        return kota;
    }

    public String getKodePos() {
        return kodePos;
    }

    public String formatAlamatLengkap() {
        return String.format("[%s] %s No. %s, %s %s",
                namaAlamat, jalan, nomorRumah, kota, kodePos);
    }

    @Override
    public String toString() {
        return formatAlamatLengkap();
    }
}
