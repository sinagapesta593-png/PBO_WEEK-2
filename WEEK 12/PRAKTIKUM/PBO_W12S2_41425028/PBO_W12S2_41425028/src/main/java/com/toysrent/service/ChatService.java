/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent.service;

/**
 *
 * @author ADVAN
 */

import com.toysrent.model.communication.ChatMessage;
import com.toysrent.model.user.Pengguna;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class ChatService {
    private final AtomicInteger chatCounter = new AtomicInteger(1);
    private final List<ChatMessage> riwayatChat = new ArrayList<>();

    public ChatMessage kirimPesan(Pengguna pengirim, Pengguna penerima, String konten) {
        ChatMessage msg = new ChatMessage("CHT-" + chatCounter.getAndIncrement(), pengirim, penerima, konten);
        riwayatChat.add(msg);
        return msg;
    }

    public List<ChatMessage> getHistoryAntara(Pengguna userA, Pengguna userB) {
        List<ChatMessage> hasil = new ArrayList<>();
        for (ChatMessage msg : riwayatChat) {
            boolean matchAB = msg.getPengirim().getId().equals(userA.getId())
                    && msg.getPenerima().getId().equals(userB.getId());
            boolean matchBA = msg.getPengirim().getId().equals(userB.getId())
                    && msg.getPenerima().getId().equals(userA.getId());
            if (matchAB || matchBA) {
                hasil.add(msg);
            }
        }
        return hasil;
    }
}
