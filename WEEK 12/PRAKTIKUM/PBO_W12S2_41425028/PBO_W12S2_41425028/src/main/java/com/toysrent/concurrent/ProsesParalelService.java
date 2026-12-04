/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent.concurrent;

/**
 *
 * @author ADVAN
 */

import com.toysrent.model.order.Pemesanan;
import com.toysrent.model.order.TransaksiLogistik;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ProsesParalelService {

    /**
     * Memproses seluruh batch pengiriman dan pengembalian pada beberapa thread
     * lalu mengumpulkan hasilnya secara terurut.
     */
    public List<String> prosesBatchLogistikParalel(Pemesanan pemesanan)
            throws InterruptedException, ExecutionException {
        // Menggabungkan seluruh batch pengiriman dan pengembalian dari pemesanan
        List<TransaksiLogistik> semuaBatch = new ArrayList<>();
        semuaBatch.addAll(pemesanan.getDaftarPengiriman());
        semuaBatch.addAll(pemesanan.getDaftarPengembalian());

        // Menentukan ukuran thread pool minimal 1 dan maksimal 4
        int jumlahThread = Math.max(1, Math.min(semuaBatch.size(), 4));
        ExecutorService executor = Executors.newFixedThreadPool(jumlahThread);
        List<Future<String>> daftarFuture = new ArrayList<>();

        try {
            for (TransaksiLogistik batch : semuaBatch) {
                Callable<String> tugasBatch = () -> {
                    String namaThread = Thread.currentThread().getName();
                    return String.format("[%s] Terproses -> %s", namaThread, batch.getSummary());
                };
                daftarFuture.add(executor.submit(tugasBatch));
            }

            List<String> hasilRekap = new ArrayList<>();
            for (Future<String> future : daftarFuture) {
                // Mengambil hasil eksekusi tiap thread
                hasilRekap.add(future.get());
            }
            return hasilRekap;
        } finally {
            // Menutup thread pool agar aplikasi tidak menggantung setelah tugas selesai
            executor.shutdown();
        }
    }
}