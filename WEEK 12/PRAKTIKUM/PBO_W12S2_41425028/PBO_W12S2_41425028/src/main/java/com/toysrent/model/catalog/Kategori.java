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
import java.util.List;

public class Kategori extends BaseEntity {
    private String namaKategori;
    private int levelKategori;
    private Kategori parentKategori;
    private final List<Kategori> subKategori = new ArrayList<>();

    public Kategori(String id, String namaKategori, int levelKategori, Kategori parentKategori) {
        super(id);
        this.namaKategori = namaKategori;
        this.levelKategori = levelKategori;
        this.parentKategori = parentKategori;
    }

    public String getNamaKategori() {
        return namaKategori;
    }

    public int getLevelKategori() {
        return levelKategori;
    }

    public Kategori getParentKategori() {
        return parentKategori;
    }

    public void tambahSubKategori(Kategori sub) {
        if (sub != null) {
            sub.parentKategori = this;
            sub.levelKategori = this.levelKategori + 1;
            subKategori.add(sub);
        }
    }

    public List<Kategori> getSubKategori() {
        return new ArrayList<>(subKategori);
    }

    /**
     * Mengembalikan jalur hirarki kategori dari akar hingga kategori saat ini.
     */
    public String getHierarchyPath() {
        if (parentKategori != null) {
            return parentKategori.getHierarchyPath() + " > " + namaKategori;
        }
        return namaKategori;
    }

    @Override
    public String getSummary() {
        return String.format("%s [Level %d]", getHierarchyPath(), levelKategori);
    }
}
