/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent.model.order;

/**
 *
 * @author ADVAN
 */

import java.time.LocalDate;

public class Pengembalian extends TransaksiLogistik {
    public Pengembalian(String metode, String lokasi, double ongkos,
                        LocalDate tanggalPengembalian, Pemesanan pemesanan) {
        super("KMB", metode, lokasi, ongkos, tanggalPengembalian, pemesanan);
    }

    @Override
    public String getTipeLogistik() {
        return "PENGEMBALIAN";
    }
}