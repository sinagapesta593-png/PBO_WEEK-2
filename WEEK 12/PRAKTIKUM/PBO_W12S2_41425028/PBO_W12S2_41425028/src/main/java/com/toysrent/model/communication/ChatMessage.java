/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent.model.communication;

/**
 *
 * @author ADVAN
 */

import com.toysrent.model.base.BaseEntity;
import com.toysrent.model.user.Pengguna;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ChatMessage extends BaseEntity {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final Pengguna pengirim;
    private final Pengguna penerima;
    private final String konten;
    private final LocalDateTime waktuKirim;

    public ChatMessage(String id, Pengguna pengirim, Pengguna penerima, String konten) {
        super(id);
        this.pengirim = pengirim;
        this.penerima = penerima;
        this.konten = konten;
        this.waktuKirim = LocalDateTime.now();
    }

    public Pengguna getPengirim() {
        return pengirim;
    }

    public Pengguna getPenerima() {
        return penerima;
    }

    public String getKonten() {
        return konten;
    }

    public LocalDateTime getWaktuKirim() {
        return waktuKirim;
    }

    public String formatChatLine() {
        return String.format("[%s] %s -> %s: %s",
                waktuKirim.format(FORMATTER), pengirim.getNamaLengkap(), penerima.getNamaLengkap(), konten);
    }

    @Override
    public String getSummary() {
        return formatChatLine();
    }
}