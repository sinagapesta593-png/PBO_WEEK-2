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
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Item extends BaseEntity {
    private static final Set<String> NAMA_ITEM_TERDAFTAR = new HashSet<>();

    private String namaItem;
    private String namaBahan;
    private int usiaTerkecil;
    private int usiaTerbesar;
    private String deskripsi;
    private Kategori kategori;
    private final List<Barang> daftarBarang = new ArrayList<>();

    public Item(String id, String namaItem, String namaBahan, int usiaTerkecil, int usiaTerbesar,
                String deskripsi, Kategori kategori) {
        super(id);
        String key = namaItem.trim().toLowerCase();
        if (NAMA_ITEM_TERDAFTAR.contains(key)) {
            throw new IllegalArgumentException("Nama item sudah terdaftar dan harus unik: " + namaItem);
        }
        if (usiaTerkecil > usiaTerbesar) {
            throw new IllegalArgumentException("Usia terkecil tidak boleh melebihi usia terbesar.");
        }
        NAMA_ITEM_TERDAFTAR.add(key);
        this.namaItem = namaItem;
        this.namaBahan = namaBahan;
        this.usiaTerkecil = usiaTerkecil;
        this.usiaTerbesar = usiaTerbesar;
        this.deskripsi = deskripsi;
        this.kategori = kategori;
    }

    public String getNamaItem() {
        return namaItem;
    }

    public String getNamaBahan() {
        return namaBahan;
    }

    public int getUsiaTerkecil() {
        return usiaTerkecil;
    }

    public int getUsiaTerbesar() {
        return usiaTerbesar;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public Kategori getKategori() {
        return kategori;
    }

    public void setKategori(Kategori kategori) {
        this.kategori = kategori;
    }

    public void tambahBarang(Barang barang) {
        if (barang != null) {
            daftarBarang.add(barang);
        }
    }

    public List<Barang> getDaftarBarang() {
        return new ArrayList<>(daftarBarang);
    }

    @Override
    public String getSummary() {
        String kat = (kategori != null) ? kategori.getNamaKategori() : "-";
        return String.format("Item '%s' (%s) | Usia %d-%d thn | Kategori: %s | Stok unit: %d",
                namaItem, namaBahan, usiaTerkecil, usiaTerbesar, kat, daftarBarang.size());
    }
}
