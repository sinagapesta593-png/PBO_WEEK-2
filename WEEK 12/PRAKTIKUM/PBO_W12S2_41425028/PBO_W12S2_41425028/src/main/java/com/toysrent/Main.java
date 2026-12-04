/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.toysrent;
/**
 *
 * @author ADVAN
 */
import com.toysrent.model.communication.ChatMessage;
import com.toysrent.model.user.Pengguna;
import com.toysrent.service.ChatService;
import com.toysrent.concurrent.ProsesParalelService;
import com.toysrent.exception.ToysRentException;
import com.toysrent.io.LaporanIoService;
import com.toysrent.model.catalog.Barang;
import com.toysrent.model.catalog.Item;
import com.toysrent.model.catalog.Kategori;
import com.toysrent.model.order.DetailPemesanan;
import com.toysrent.model.order.Pemesanan;
import com.toysrent.model.order.Pengembalian;
import com.toysrent.model.order.Pengiriman;
import com.toysrent.model.order.StatusMaster;
import com.toysrent.model.user.Admin;
import com.toysrent.model.user.Alamat;
import com.toysrent.model.user.Anggota;
import com.toysrent.model.user.MembershipLevel;
import com.toysrent.service.AiCodeAuditService;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class Main {
    public static void main(String[] args) {
        // 1. Inisialisasi level keanggotaan (dapat diperbarui manajemen)
        MembershipLevel bronze = new MembershipLevel("Bronze", 0, "Level awal anggota");
        MembershipLevel silver = new MembershipLevel("Silver", 100, "Tarif lebih hemat dan royalti meningkat");
        MembershipLevel gold = new MembershipLevel("Gold", 250, "Keuntungan terbaik untuk anggota aktif");

        // 2. Inisialisasi hirarki kategori
        Kategori motorikKasar = new Kategori("KAT-1", "Motorik Kasar", 1, null);
        Kategori rumahRumahan = new Kategori("KAT-2", "Rumah-Rumahan", 2, motorikKasar);
        Kategori rumahLego = new Kategori("KAT-3", "Rumah Lego", 3, rumahRumahan);
        motorikKasar.tambahSubKategori(rumahRumahan);
        rumahRumahan.tambahSubKategori(rumahLego);
        System.out.println("Kategori aktif: " + rumahLego.getSummary());

        // 3. Inisialisasi pengguna (polymorphism lewat tipe Pengguna)
        Pengguna admin = new Admin("USR-ADM-1", "Rina Admin", "rina@toysrent.id",
                LocalDate.of(1995, 5, 12), "1207015505950001", "081200001111", "Gudang Del", "ADM-01");
        Anggota anggota = new Anggota("USR-MBR-1", "Sari Penyewa", "sari@mail.com",
                LocalDate.of(1999, 8, 20), "1207016008990002", "081200002222", "Jl. Sisingamangaraja", bronze);

        // Menambahkan beberapa alamat unik berdasarkan nama alamat
        anggota.tambahAlamat(new Alamat("Rumah", "Jl. Sisingamangaraja", "10", "Balige", "22312"));
        anggota.tambahAlamat(new Alamat("Kantor", "Jl. DI Panjaitan", "45", "Medan", "20152"));

        // 4. Membuat item dan unit barang beserta tarif per level
        Item sepedaItem = new Item("ITM-1", "Sepeda Plastik", "Plastik ABS", 2, 6,
                "Sepeda anak roda tiga yang aman", motorikKasar);
        Barang sepeda1 = new Barang("Merah", 2, "Sangat Baik", "https://img.toysrent.id/sepeda-1.jpg", sepedaItem, admin);
        sepeda1.setTarifLevel("Bronze", 5.0, 20000);
        sepeda1.setTarifLevel("Silver", 10.0, 15000);
        sepeda1.setTarifLevel("Gold", 15.0, 10000);

        Item puzzleItem = new Item("ITM-2", "Puzzle Lantai", "EVA Foam", 3, 8,
                "Puzzle lantai edukatif", motorikKasar);
        Barang puzzle1 = new Barang("Biru", 1, "Baik", "https://img.toysrent.id/puzzle-1.jpg", puzzleItem, admin);
        puzzle1.setTarifLevel("Bronze", 5.0, 15000);
        puzzle1.setTarifLevel("Silver", 10.0, 12000);
        puzzle1.setTarifLevel("Gold", 15.0, 8000);

        // 5. Master status pemesanan & barang pesanan
        StatusMaster stDikonfirmasi = new StatusMaster("ST-KONF", "Sedang Dikonfirmasi", "Menunggu konfirmasi admin & penyewa", "PEMESANAN");
        StatusMaster stSewa = new StatusMaster("ST-SEWA", "Dalam Masa Sewa", "Barang aktif disewa", "BARANG_PESANAN");

        // 6. Fitur chat antara anggota dan admin
        ChatService chatService = new ChatService();
        chatService.kirimPesan(anggota, admin, "Halo min, apakah Sepeda Plastik dan Puzzle Lantai ready?");
        chatService.kirimPesan(admin, anggota, "Sepeda ready dikirim hari ini, Puzzle menyusul 2 hari lagi ya.");
        for (ChatMessage msg : chatService.getHistoryAntara(anggota, admin)) {
            System.out.println(msg.formatChatLine());
        }

        // 7. Membuat pemesanan dengan 2 barang, durasi berbeda, dan pengiriman/pengembalian bertahap
        Alamat alamatKirim = anggota.pilihAlamat("Rumah");
        Pemesanan pesanan = new Pemesanan(anggota, alamatKirim, stDikonfirmasi);

        double tarifSepedaBronze = sepeda1.getTarifForLevel(anggota.getLevel().getNamaLevel()).getHargaSewaPerPekan();
        double tarifPuzzleBronze = puzzle1.getTarifForLevel(anggota.getLevel().getNamaLevel()).getHargaSewaPerPekan();

        DetailPemesanan detSepeda = new DetailPemesanan(sepeda1, LocalDate.now(), 28, tarifSepedaBronze * 4, stSewa);
        DetailPemesanan detPuzzle = new DetailPemesanan(puzzle1, LocalDate.now().plusDays(2), 14, tarifPuzzleBronze * 2, stSewa);
        pesanan.tambahDetailItem(detSepeda);
        pesanan.tambahDetailItem(detPuzzle);

        // Batch pengiriman bertahap
        Pengiriman kirim1 = new Pengiriman("Kirim ke Alamat", alamatKirim.formatAlamatLengkap(), 10000, LocalDate.now(), pesanan);
        kirim1.tambahBarangBatch(sepeda1);
        Pengiriman kirim2 = new Pengiriman("Kirim ke Alamat", alamatKirim.formatAlamatLengkap(), 10000, LocalDate.now().plusDays(2), pesanan);
        kirim2.tambahBarangBatch(puzzle1);
        pesanan.tambahPengiriman(kirim1);
        pesanan.tambahPengiriman(kirim2);

        // Batch pengembalian sesuai tanggal kembali masing-masing barang
        Pengembalian kembali1 = new Pengembalian("Ambil di Gudang", "Gudang Del", 0, detSepeda.getTanggalKembali(), pesanan);
        kembali1.tambahBarangBatch(sepeda1);
        Pengembalian kembali2 = new Pengembalian("Jemput di Alamat", alamatKirim.formatAlamatLengkap(), 12000, detPuzzle.getTanggalKembali(), pesanan);
        kembali2.tambahBarangBatch(puzzle1);
        pesanan.tambahPengembalian(kembali1);
        pesanan.tambahPengembalian(kembali2);

        System.out.println(pesanan.getSummary());

        // 8. Poin & evaluasi level anggota + review barang
        anggota.tambahPoin(120);
        anggota.evaluasiLevel(java.util.List.of(bronze, silver, gold));
        System.out.println(anggota.getSummary());

        sepeda1.catatPenyewa(anggota);
        boolean reviewBerhasil = sepeda1.tambahReview(anggota, "Anak sangat suka dan sepedanya kokoh.", LocalDate.now());
        System.out.println("Review Sepeda Plastik tercatat: " + reviewBerhasil);

        // 9. Menjalankan 5 langkah Audit AI Code Generated
        System.out.println();
        AiCodeAuditService auditService = new AiCodeAuditService();
        auditService.runAuditChecklist();
        System.out.println(auditService.getAuditSummary());
    }
}
