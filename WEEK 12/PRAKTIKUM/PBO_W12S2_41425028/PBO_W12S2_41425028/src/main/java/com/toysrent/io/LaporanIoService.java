/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent.io;

/**
 *
 * @author ADVAN
 */

 import com.toysrent.model.order.Pemesanan;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class LaporanIoService {

    /**
     * Menulis ringkasan pemesanan dan 5 tahap audit ke file tujuan menggunakan I/O Stream.
     */
    public void tulisLaporanPemesanan(Path targetFile, Pemesanan pemesanan, List<String> catatanAudit)
            throws IOException {
        // Membuat folder induk secara otomatis jika belum ada
        if (targetFile.getParent() != null) {
            Files.createDirectories(targetFile.getParent());
        }

        // Menggunakan try-with-resources agar stream tertutup otomatis setelah selesai dipakai
        try (BufferedWriter writer = Files.newBufferedWriter(targetFile, StandardCharsets.UTF_8)) {
            writer.write("=== LAPORAN TOYSRENT (PBO W12S3) ===");
            writer.newLine();
            writer.write(pemesanan.getSummary());
            writer.newLine();
            writer.write("--- Alur Audit: 5 Tahap ---");
            writer.newLine();
            for (String langkah : catatanAudit) {
                writer.write(langkah);
                writer.newLine();
            }
            // Memastikan seluruh buffer tertulis ke disk
            writer.flush();
        }
    }

    /**
     * Membaca kembali isi file laporan baris demi baris menggunakan BufferedReader.
     */
    public List<String> bacaLaporan(Path sourceFile) throws IOException {
        List<String> barisHasil = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(sourceFile, StandardCharsets.UTF_8)) {
            String baris;
            while ((baris = reader.readLine()) != null) {
                barisHasil.add(baris);
            }
        }
        return barisHasil;
    }
}

