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
import com.toysrent.model.user.Alamat;
import com.toysrent.model.user.Anggota;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Pemesanan extends BaseEntity {
    private final LocalDateTime tanggalWaktuPemesanan;
    private final Anggota penyewa;
    private Alamat alamatTujuan;
    private StatusMaster statusPemesanan;
    private final List<DetailPemesanan> detailItems = new ArrayList<>();
    private final List<Pengiriman> daftarPengiriman = new ArrayList<>();
    private final List<Pengembalian> daftarPengembalian = new ArrayList<>();

    public Pemesanan(Anggota penyewa, Alamat alamatTujuan, StatusMaster statusAwal) {
        super(IdGenerator.nextPemesananId());
        this.tanggalWaktuPemesanan = LocalDateTime.now();
        this.penyewa = penyewa;
        this.alamatTujuan = alamatTujuan;
        this.statusPemesanan = statusAwal;
        if (penyewa != null) {
            penyewa.tambahPemesanan(this);
        }
    }

    public LocalDateTime getTanggalWaktuPemesanan() {
        return tanggalWaktuPemesanan;
    }

    public Anggota getPenyewa() {
        return penyewa;
    }

    public Alamat getAlamatTujuan() {
        return alamatTujuan;
    }

    public void setAlamatTujuan(Alamat alamatTujuan) {
        this.alamatTujuan = alamatTujuan;
    }

    public StatusMaster getStatusPemesanan() {
        return statusPemesanan;
    }

    public void updateStatus(StatusMaster statusBaru) {
        if (statusBaru != null) {
            this.statusPemesanan = statusBaru;
        }
    }

    public void tambahDetailItem(DetailPemesanan detail) {
        if (detail != null) {
            detailItems.add(detail);
        }
    }

    public List<DetailPemesanan> getDetailItems() {
        return new ArrayList<>(detailItems);
    }

    public int getKuantitasBarang() {
        return detailItems.size();
    }

    /**
     * Menjumlahkan seluruh harga sewa dari setiap barang yang dipesan.
     */
    public double hitungNominalHargaSewa() {
        return detailItems.stream()
                .mapToDouble(DetailPemesanan::getHargaSewaItem)
                .sum();
    }

    /**
     * Menjumlahkan seluruh ongkos dari batch pengiriman dan pengembalian.
     */
    public double hitungNominalOngkos() {
        double ongkosKirim = daftarPengiriman.stream()
                .mapToDouble(TransaksiLogistik::getOngkos)
                .sum();
        double ongkosKembali = daftarPengembalian.stream()
                .mapToDouble(TransaksiLogistik::getOngkos)
                .sum();
        return ongkosKirim + ongkosKembali;
    }

    public void tambahPengiriman(Pengiriman pengiriman) {
        if (pengiriman != null) {
            daftarPengiriman.add(pengiriman);
        }
    }

    public List<Pengiriman> getDaftarPengiriman() {
        return new ArrayList<>(daftarPengiriman);
    }

    public void tambahPengembalian(Pengembalian pengembalian) {
        if (pengembalian != null) {
            daftarPengembalian.add(pengembalian);
        }
    }

    public List<Pengembalian> getDaftarPengembalian() {
        return new ArrayList<>(daftarPengembalian);
    }

    @Override
    public String getSummary() {
        String namaStatus = (statusPemesanan != null) ? statusPemesanan.getNamaStatus() : "-";
        return String.format("Pesanan %s | Penyewa: %s | Qty: %d | Status: %s | Sewa: Rp%.0f | Ongkos: Rp%.0f",
                id, penyewa.getNamaLengkap(), getKuantitasBarang(), namaStatus,
                hitungNominalHargaSewa(), hitungNominalOngkos());
    }
}
