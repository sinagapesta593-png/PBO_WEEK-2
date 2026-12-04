/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent.model.catalog;

/**
 *
 * @author ADVAN
 */

import com.toysrent.model.base.BaseEntity;
import com.toysrent.model.user.Anggota;
import java.time.LocalDate;

public class Review extends BaseEntity {
    private final Anggota reviewer;
    private final Barang barang;
    private final String deskripsi;
    private final LocalDate tanggalReview;

    public Review(String id, Anggota reviewer, Barang barang, String deskripsi, LocalDate tanggalReview) {
        super(id);
        this.reviewer = reviewer;
        this.barang = barang;
        this.deskripsi = deskripsi;
        this.tanggalReview = tanggalReview;
    }

    public Anggota getReviewer() {
        return reviewer;
    }

    public Barang getBarang() {
        return barang;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public LocalDate getTanggalReview() {
        return tanggalReview;
    }

    @Override
    public String getSummary() {
        return String.format("[%s] %s: \"%s\" (oleh %s)",
                tanggalReview, barang.getId(), deskripsi, reviewer.getNamaLengkap());
    }
}