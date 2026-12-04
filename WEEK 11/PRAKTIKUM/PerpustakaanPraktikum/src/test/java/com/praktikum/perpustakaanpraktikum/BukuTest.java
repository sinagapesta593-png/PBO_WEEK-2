/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.praktikum.perpustakaanpraktikum;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author ADVAN
 */
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

class BukuTest {

    private Buku buku;

    @BeforeEach
    void setUp() {
        buku = new BukuCetak("Pemrograman Java", 5);
    }

    // --- 2 KASUS NORMAL ---

    @Test
    void testPinjamBukuKasusNormal() {
        buku.pinjamAman();
        assertEquals(4, buku.getStok());
    }

    @Test
    void testKembalikanBukuKasusNormal() {
        buku.pinjamAman();
        buku.kembalikan();
        assertEquals(5, buku.getStok());
    }

    // --- 2 KASUS BATAS ---

    @Test
    void testStokBatasNolBolehDibuat() {
        Buku bukuKosong = new Buku("Buku Langka", 0);
        assertEquals(0, bukuKosong.getStok());
    }

    @Test
    void testDendaBatasNolHariTerlambat() {
        assertEquals(0, buku.hitungDenda(0));
    }

    // --- 2 EXCEPTION ---

    @Test
    void testExceptionJudulKosong() {
        assertThrows(IllegalArgumentException.class, () -> new Buku("   ", 2));
    }

    @Test
    void testExceptionPinjamSaatStokHabis() {
        Buku habis = new Buku("Algoritma", 0);
        assertThrows(IllegalStateException.class, habis::pinjamAman);
    }

    // --- @PARAMETERIZEDTEST (4 variasi input) ---

    @ParameterizedTest
    @CsvSource({
        "1, 3000",
        "2, 6000",
        "4, 12000",
        "5, 15000"
    })
    void testDendaBukuCetakParameterized(int hari, int expectedDenda) {
        assertEquals(expectedDenda, buku.hitungDenda(hari));
    }

    // --- POLYMORPHISM (1 test) ---

    @Test
    void testPolymorphismAntarJenisBuku() {
        Buku cetak = new BukuCetak("Struktur Data", 2);
        Buku ebook = new EBook("Basis Data", 10);

        assertEquals(9000, cetak.hitungDenda(3));
        assertEquals(3000, ebook.hitungDenda(3));
    }

    // --- KONKURENSI (2 test: dengan & tanpa synchronized) ---

    @Test
    void testKonkurensiDenganSynchronized() throws InterruptedException {
        Buku sharedBuku = new Buku("Sistem Operasi", 100);
        int jumlahThread = 100;
        ExecutorService pool = Executors.newFixedThreadPool(20);
        CountDownLatch latch = new CountDownLatch(jumlahThread);

        for (int i = 0; i < jumlahThread; i++) {
            pool.submit(() -> {
                try {
                    sharedBuku.pinjamAman();
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        pool.shutdown();

        assertEquals(0, sharedBuku.getStok());
    }

    @Test
    void testKonkurensiTanpaSynchronized() throws InterruptedException {
        Buku sharedBuku = new Buku("Jaringan Komputer", 100);
        int jumlahThread = 100;
        ExecutorService pool = Executors.newFixedThreadPool(20);
        CountDownLatch latch = new CountDownLatch(jumlahThread);

        for (int i = 0; i < jumlahThread; i++) {
            pool.submit(() -> {
                try {
                    sharedBuku.pinjamTidakAman();
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        pool.shutdown();

        System.out.println("[Tanpa synchronized] Sisa stok: " + sharedBuku.getStok());
        assertTrue(sharedBuku.getStok() >= 0);
    }
}