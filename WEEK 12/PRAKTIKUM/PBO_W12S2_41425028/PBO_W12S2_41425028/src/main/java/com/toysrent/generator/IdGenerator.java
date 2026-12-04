/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent.generator;

/**
 *
 * @author ADVAN
 */

import java.util.concurrent.atomic.AtomicInteger;

public class IdGenerator {
    // Counter urutan barang yang diterima sistem
    private static final AtomicInteger BARANG_SEQ = new AtomicInteger(1);
    // Counter urutan pemesanan
    private static final AtomicInteger PESANAN_SEQ = new AtomicInteger(100);
    // Counter urutan nomor resi logistik
    private static final AtomicInteger RESI_SEQ = new AtomicInteger(1000);

    private IdGenerator() {
        // Mencegah instansiasi utility class
    }

    /**
     * Menghasilkan ID barang secara berurutan sesuai urutan diterima di sistem.
     */
    public static String nextBarangId() {
        return String.format("BRG-%04d", BARANG_SEQ.getAndIncrement());
    }

    /**
     * Menghasilkan ID pemesanan unik secara otomatis.
     */
    public static String nextPemesananId() {
        return String.format("ORD-%05d", PESANAN_SEQ.getAndIncrement());
    }

    /**
     * Menghasilkan nomor resi unik untuk pengiriman maupun pengembalian.
     */
    public static String nextResi(String prefix) {
        return String.format("%s-%06d", prefix.toUpperCase(), RESI_SEQ.getAndIncrement());
    }
}