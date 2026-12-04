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

public class Pengiriman extends TransaksiLogistik {
    public Pengiriman(String metode, String lokasi, double ongkos,
                      LocalDate tanggalPengiriman, Pemesanan pemesanan) {
        super("KRM", metode, lokasi, ongkos, tanggalPengiriman, pemesanan);
    }

    @Override
    public String getTipeLogistik() {
        return "PENGIRIMAN";
    }
}
