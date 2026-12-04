/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent.model.user;

/**
 *
 * @author ADVAN
 */

import com.toysrent.model.base.BaseEntity;
import java.time.LocalDate;

public abstract class Pengguna extends BaseEntity {
    protected String namaLengkap;
    protected String email;
    protected LocalDate tanggalLahir;
    protected String noKtp;
    protected String noTelepon;
    protected String alamatUtama;

    protected Pengguna(String id, String namaLengkap, String email, LocalDate tanggalLahir,
                       String noKtp, String noTelepon, String alamatUtama) {
        super(id);
        this.namaLengkap = namaLengkap;
        this.email = email;
        this.tanggalLahir = tanggalLahir;
        this.noKtp = noKtp;
        this.noTelepon = noTelepon;
        this.alamatUtama = alamatUtama;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getTanggalLahir() {
        return tanggalLahir;
    }

    public String getNoKtp() {
        return noKtp;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public String getAlamatUtama() {
        return alamatUtama;
    }

    public void setAlamatUtama(String alamatUtama) {
        this.alamatUtama = alamatUtama;
    }

    /**
     * Polymorphic method untuk mengidentifikasi peran pengguna.
     */
    public abstract String getRole();

    @Override
    public String getSummary() {
        return String.format("%s (%s) - %s", namaLengkap, getRole(), email);
    }
}
