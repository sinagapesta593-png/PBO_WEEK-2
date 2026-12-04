/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent;

/**
 *
 * @author ADVAN
 */

import com.toysrent.exception.ToysRentException;
import com.toysrent.io.LaporanIoService;
import com.toysrent.model.catalog.Barang;
import com.toysrent.model.catalog.Item;
import com.toysrent.model.catalog.Kategori;
import com.toysrent.model.order.DetailPemesanan;
import com.toysrent.model.order.Pemesanan;
import com.toysrent.model.order.Pengiriman;
import com.toysrent.model.order.StatusMaster;
import com.toysrent.model.user.Admin;
import com.toysrent.model.user.Alamat;
import com.toysrent.model.user.Anggota;
import com.toysrent.model.user.MembershipLevel;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

public class ToysRentW12S3Test {

    @Test
    public void testExceptionSaatReviewOlehBukanPenyewa() {
        MembershipLevel bronze = new MembershipLevel("Bronze", 0, "Awal");
        Admin admin = new Admin("A1", "Admin", "adm@mail.com",
                LocalDate.of(1995, 1, 1), "111", "0811", "Gudang", "ADM1");
        Anggota anggota = new Anggota("U1", "Rudi", "rudi@mail.com",
                LocalDate.of(2000, 1, 1), "222", "0812", "Balige", bronze);
        Kategori kat = new Kategori("K1", "Motorik Halus", 1, null);
        Item item = new Item("I1", "Puzzle Balok", "Kayu", 2, 6, "Mainan balok", kat);
        Barang barang = new Barang("Biru", 0, "Baru", "http://img/balok.jpg", item, admin);

        // Nilai harapan: melempar ToysRentException karena anggota belum menyewa barang
        ToysRentException thrown = assertThrows(ToysRentException.class, () -> {
            if (!barang.tambahReview(anggota, "Ulasan awal", LocalDate.now())) {
                throw new ToysRentException("ERR_REVIEW_NOT_ALLOWED", "Tidak berhak mereview");
            }
        });

        assertEquals("ERR_REVIEW_NOT_ALLOWED", thrown.getKodeError());
    }

    @Test
    public void testIoStreamTulisDanBacaLaporan(@TempDir Path tempDir) throws IOException {
        MembershipLevel bronze = new MembershipLevel("Bronze", 0, "Awal");
        Admin admin = new Admin("A1", "Admin", "adm@mail.com",
                LocalDate.of(1995, 1, 1), "111", "0811", "Gudang", "ADM1");
        Anggota anggota = new Anggota("U1", "Sinta", "sinta@mail.com",
                LocalDate.of(2000, 1, 1), "222", "0812", "Medan", bronze);
        Alamat alamat = new Alamat("Rumah", "Jl. Gatot Subroto", "5", "Medan", "20112");
        anggota.tambahAlamat(alamat);

        Kategori kat = new Kategori("K1", "Motorik Kasar", 1, null);
        Item item = new Item("I1", "Ayunan Anak", "Besi", 3, 7, "Ayunan taman", kat);
        Barang barang = new Barang("Kuning", 1, "Baik", "http://img/ayunan.jpg", item, admin);

        StatusMaster stPesan = new StatusMaster("S1", "Dalam Masa Sewa", "Aktif", "PEMESANAN");
        StatusMaster stBarang = new StatusMaster("S2", "Dalam Masa Sewa", "Disewa", "BARANG_PESANAN");

        Pemesanan pesanan = new Pemesanan(anggota, alamat, stPesan);
        pesanan.tambahDetailItem(new DetailPemesanan(barang, LocalDate.now(), 7, 25000, stBarang));
        pesanan.tambahPengiriman(new Pengiriman("Kirim ke Alamat", alamat.formatAlamatLengkap(), 15000, LocalDate.now(), pesanan));

        LaporanIoService ioService = new LaporanIoService();
        Path file = tempDir.resolve("tes_laporan.txt");
        ioService.tulisLaporanPemesanan(file, pesanan, List.of("1. Tulis kebutuhan", "4. Tulis test JUnit"));

        List<String> isi = ioService.bacaLaporan(file);
        assertFalse(isi.isEmpty());
        assertTrue(isi.get(0).contains("LAPORAN TOYSRENT"));
        assertEquals(25000.0, pesanan.hitungNominalHargaSewa(), 0.01);
        assertEquals(15000.0, pesanan.hitungNominalOngkos(), 0.01);
    }
}