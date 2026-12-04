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
import com.toysrent.model.order.StatusMaster;
import java.time.LocalDate;

public class Admin extends Pengguna {
    private final String kodeAdmin;

    public Admin(String id, String namaLengkap, String email, LocalDate tanggalLahir,
                 String noKtp, String noTelepon, String alamatUtama, String kodeAdmin) {
        super(id, namaLengkap, email, tanggalLahir, noKtp, noTelepon, alamatUtama);
        this.kodeAdmin = kodeAdmin;
    }

    public String getKodeAdmin() {
        return kodeAdmin;
    }

    /**
     * Mengonfirmasi pemesanan dan mengubah status pemesanan sesuai hasil kesepakatan.
     */
    public void konfirmasiPemesanan(Pemesanan pemesanan, StatusMaster statusSetelahKonfirmasi) {
        if (pemesanan != null && statusSetelahKonfirmasi != null) {
            pemesanan.updateStatus(statusSetelahKonfirmasi);
        }
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }

    @Override
    public String getSummary() {
        return String.format("Admin %s (%s) - %s", namaLengkap, kodeAdmin, email);
    }
}
