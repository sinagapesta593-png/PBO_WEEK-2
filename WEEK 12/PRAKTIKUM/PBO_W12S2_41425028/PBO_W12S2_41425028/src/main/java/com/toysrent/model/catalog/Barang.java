/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent.model.catalog;

/**
 *
 * @author ADVAN
 */
import com.toysrent.generator.IdGenerator;
import com.toysrent.model.base.BaseEntity;
import com.toysrent.model.user.Anggota;
import com.toysrent.model.user.Pengguna;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Barang extends BaseEntity {
    private String warna;
    private int lamaPenggunaanBulan;
    private String kondisi;
    private String urlFoto;
    private final Item item;
    private final Pengguna pemilik;
    private final Map<String, TarifLevel> tarifPerLevel = new LinkedHashMap<>();
    private final List<Review> daftarReview = new ArrayList<>();
    // Mencatat anggota yang sedang atau pernah menyewa barang ini untuk validasi review
    private final Set<String> penyewaTerverifikasiIds = new HashSet<>();

    public Barang(String warna, int lamaPenggunaanBulan, String kondisi, String urlFoto,
                  Item item, Pengguna pemilik) {
        super(IdGenerator.nextBarangId());
        this.warna = warna;
        this.lamaPenggunaanBulan = lamaPenggunaanBulan;
        this.kondisi = kondisi;
        this.urlFoto = urlFoto;
        this.item = item;
        this.pemilik = pemilik;
        if (item != null) {
            item.tambahBarang(this);
        }
    }

    public String getWarna() {
        return warna;
    }

    public int getLamaPenggunaanBulan() {
        return lamaPenggunaanBulan;
    }

    public String getKondisi() {
        return kondisi;
    }

    public void setKondisi(String kondisi) {
        this.kondisi = kondisi;
    }

    public String getUrlFoto() {
        return urlFoto;
    }

    public Item getItem() {
        return item;
    }

    public Pengguna getPemilik() {
        return pemilik;
    }

    /**
     * Menetapkan tarif sewa dan persentase royalti untuk level keanggotaan tertentu.
     */
    public void setTarifLevel(String namaLevel, double persentaseRoyalti, double hargaSewaPerPekan) {
        String key = namaLevel.trim().toUpperCase();
        tarifPerLevel.put(key, new TarifLevel(namaLevel, persentaseRoyalti, hargaSewaPerPekan));
    }

    public TarifLevel getTarifForLevel(String namaLevel) {
        if (namaLevel == null) {
            return null;
        }
        return tarifPerLevel.get(namaLevel.trim().toUpperCase());
    }

    /**
     * Mendaftarkan anggota sebagai penyewa yang sah (sedang/pernah menyewa barang ini).
     */
    public void catatPenyewa(Anggota anggota) {
        if (anggota != null) {
            penyewaTerverifikasiIds.add(anggota.getId());
        }
    }

    /**
     * Menambahkan review jika anggota sedang atau pernah menyewa barang ini.
     */
    public boolean tambahReview(Anggota anggota, String deskripsi, LocalDate tanggalReview) {
        if (anggota == null || !penyewaTerverifikasiIds.contains(anggota.getId())) {
            return false;
        }
        Review review = new Review("REV-" + (daftarReview.size() + 1), anggota, this, deskripsi, tanggalReview);
        daftarReview.add(review);
        return true;
    }

    public List<Review> getDaftarReview() {
        return new ArrayList<>(daftarReview);
    }

    @Override
    public String getSummary() {
        String namaItem = (item != null) ? item.getNamaItem() : "Item";
        return String.format("%s - %s | Warna: %s | Kondisi: %s | Review: %d",
                id, namaItem, warna, kondisi, daftarReview.size());
    }
}
