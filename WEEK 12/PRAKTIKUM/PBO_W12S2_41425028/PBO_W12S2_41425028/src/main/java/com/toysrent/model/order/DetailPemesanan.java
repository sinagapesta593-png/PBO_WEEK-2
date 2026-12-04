/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent.model.order;

/**
 *
 * @author ADVAN
 */

import com.toysrent.model.catalog.Barang;
import java.time.LocalDate;

public class DetailPemesanan {
    private final Barang barang;
    private LocalDate tanggalSewa;
    private final int durasiHari;
    private LocalDate tanggalKembali;
    private final double hargaSewaItem;
    private StatusMaster statusBarangPesanan;

    public DetailPemesanan(Barang barang, LocalDate tanggalSewa, int durasiHari,
                           double hargaSewaItem, StatusMaster statusAwal) {
        this.barang = barang;
        this.tanggalSewa = tanggalSewa;
        this.durasiHari = durasiHari;
        this.tanggalKembali = tanggalSewa.plusDays(durasiHari);
        this.hargaSewaItem = hargaSewaItem;
        this.statusBarangPesanan = statusAwal;
    }

    public Barang getBarang() {
        return barang;
    }

    public LocalDate getTanggalSewa() {
        return tanggalSewa;
    }

    /**
     * Memperbarui tanggal sewa aktual saat barang sampai di tangan penyewa
     * serta menyesuaikan tanggal kembali secara otomatis.
     */
    public void setTanggalSewaAktual(LocalDate tanggalSampai) {
        this.tanggalSewa = tanggalSampai;
        this.tanggalKembali = tanggalSampai.plusDays(durasiHari);
    }

    public int getDurasiHari() {
        return durasiHari;
    }

    public LocalDate getTanggalKembali() {
        return tanggalKembali;
    }

    public double getHargaSewaItem() {
        return hargaSewaItem;
    }

    public StatusMaster getStatusBarangPesanan() {
        return statusBarangPesanan;
    }

    public void setStatusBarangPesanan(StatusMaster statusBarangPesanan) {
        this.statusBarangPesanan = statusBarangPesanan;
    }
}