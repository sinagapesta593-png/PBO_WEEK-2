/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent.model.order;

/**
 *
 * @author ADVAN
 */

 import com.toysrent.generator.IdGenerator;
import com.toysrent.model.base.BaseEntity;
import com.toysrent.model.catalog.Barang;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class TransaksiLogistik extends BaseEntity {
    protected final String nomorResi;
    protected final String metode; // misal: "Ambil di Gudang", "Kirim ke Alamat", "Jemput di Alamat"
    protected final String lokasi;
    protected final double ongkos;
    protected final LocalDate tanggalProses;
    protected final Pemesanan pemesanan;
    protected final List<Barang> barangBatch = new ArrayList<>();

    protected TransaksiLogistik(String prefixResi, String metode, String lokasi,
                                  double ongkos, LocalDate tanggalProses, Pemesanan pemesanan) {
        super(IdGenerator.nextResi(prefixResi));
        this.nomorResi = this.id;
        this.metode = metode;
        this.lokasi = lokasi;
        this.ongkos = ongkos;
        this.tanggalProses = tanggalProses;
        this.pemesanan = pemesanan;
    }

    public String getNomorResi() {
        return nomorResi;
    }

    public String getMetode() {
        return metode;
    }

    public String getLokasi() {
        return lokasi;
    }

    public double getOngkos() {
        return ongkos;
    }

    public LocalDate getTanggalProses() {
        return tanggalProses;
    }

    public Pemesanan getPemesanan() {
        return pemesanan;
    }

    public void tambahBarangBatch(Barang barang) {
        if (barang != null) {
            barangBatch.add(barang);
        }
    }

    public List<Barang> getBarangBatch() {
        return new ArrayList<>(barangBatch);
    }

    public abstract String getTipeLogistik();

    @Override
    public String getSummary() {
        return String.format("[%s] Resi: %s | Metode: %s | Tgl: %s | Ongkos: Rp%.0f | Unit: %d",
                getTipeLogistik(), nomorResi, metode, tanggalProses, ongkos, barangBatch.size());
    }
}
