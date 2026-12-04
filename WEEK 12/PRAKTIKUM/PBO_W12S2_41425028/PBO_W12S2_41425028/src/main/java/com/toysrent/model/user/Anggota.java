/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent.model.user;

/**
 *
 * @author ADVAN
 */

import com.toysrent.model.order.Pemesanan;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Anggota extends Pengguna {
    private int poin;
    private MembershipLevel level;
    // Key menggunakan nama alamat (case-insensitive) agar unik per nama alamat
    private final Map<String, Alamat> daftarAlamat = new LinkedHashMap<>();
    private final List<Pemesanan> riwayatPemesanan = new ArrayList<>();

    public Anggota(String id, String namaLengkap, String email, LocalDate tanggalLahir,
                   String noKtp, String noTelepon, String alamatUtama, MembershipLevel levelAwal) {
        super(id, namaLengkap, email, tanggalLahir, noKtp, noTelepon, alamatUtama);
        this.level = levelAwal;
        this.poin = 0;
    }

    public int getPoin() {
        return poin;
    }

    public MembershipLevel getLevel() {
        return level;
    }

    /**
     * Menambahkan atau memperbarui alamat berdasarkan nama alamat yang unik.
     */
    public void tambahAlamat(Alamat alamat) {
        if (alamat == null || alamat.getNamaAlamat() == null || alamat.getNamaAlamat().isBlank()) {
            throw new IllegalArgumentException("Nama alamat tidak boleh kosong.");
        }
        daftarAlamat.put(alamat.getNamaAlamat().trim().toLowerCase(), alamat);
    }

    /**
     * Memilih alamat tujuan pengiriman/penjemputan berdasarkan nama alamat.
     */
    public Alamat pilihAlamat(String namaAlamat) {
        if (namaAlamat == null) {
            return null;
        }
        return daftarAlamat.get(namaAlamat.trim().toLowerCase());
    }

    public List<Alamat> getDaftarAlamat() {
        return new ArrayList<>(daftarAlamat.values());
    }

    public void tambahPoin(int tambahanPoin) {
        if (tambahanPoin > 0) {
            this.poin += tambahanPoin;
        }
    }

    /**
     * Mengevaluasi ulang level keanggotaan berdasarkan daftar level yang tersedia
     * dan batas minimum poin terkini dari manajemen.
     */
    public void evaluasiLevel(List<MembershipLevel> semuaLevel) {
        if (semuaLevel == null || semuaLevel.isEmpty()) {
            return;
        }
        semuaLevel.stream()
                .filter(l -> l.isEligible(this.poin))
                .max(Comparator.comparingInt(MembershipLevel::getMinimumPoin))
                .ifPresent(tertinggi -> this.level = tertinggi);
    }

    public void tambahPemesanan(Pemesanan pemesanan) {
        if (pemesanan != null) {
            riwayatPemesanan.add(pemesanan);
        }
    }

    public List<Pemesanan> getRiwayatPemesanan() {
        return new ArrayList<>(riwayatPemesanan);
    }

    @Override
    public String getRole() {
        return "ANGGOTA";
    }

    @Override
    public String getSummary() {
        String namaLvl = (level != null) ? level.getNamaLevel() : "Tanpa Level";
        return String.format("Anggota %s | Level: %s | Poin: %d | Jumlah Alamat: %d",
                namaLengkap, namaLvl, poin, daftarAlamat.size());
    }
}