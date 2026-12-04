/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.praktikum.bank.junittest;

import java.time.Duration;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;

/**
 *
 * @author ADVAN
 */
public class RekeningBankTest {
    private RekeningBank rekening;

    @BeforeEach
    void setUp() {
        rekening = new RekeningBank(0);
    }

    @Test
    @DisplayName("Skenario 1: Transaksi setor dan tarik normal secara sekuensial")
    void testTransaksiNormal() throws InterruptedException {
        rekening.setor(50000);
        rekening.tarikDenganTunggu(20000);
        assertEquals(30000, rekening.getSaldo(), "Saldo akhir harus tepat 30000");
    }

    @Test
    @DisplayName("Skenario 2: Input nominal negatif atau nol harus melempar Exception")
    void testInputTidakValid() {
        assertThrows(IllegalArgumentException.class, () -> {
            rekening.setor(-5000);
        }, "Setor negatif harus ditolak dengan IllegalArgumentException");
    }

    @Test
    @DisplayName("Skenario 3: Bebas Race Condition pada eksekusi 100 Thread bersamaan")
    void testConcurrencySetor() throws InterruptedException {
        int jumlahThread = 100;
        int nominalSetor = 1000;
        ExecutorService executor = Executors.newFixedThreadPool(20);
        CountDownLatch latch = new CountDownLatch(jumlahThread);

        for (int i = 0; i < jumlahThread; i++) {
            executor.submit(() -> {
                try {
                    rekening.setor(nominalSetor);
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        executor.shutdown();

        assertEquals(100000, rekening.getSaldo(),
                "Saldo harus tepat 100000 tanpa kehilangan data akibat race condition");
    }

    @Test
    @DisplayName("Skenario 4: Koordinasi Thread menggunakan wait() dan notifyAll()")
    void testWaitNotifyTarikTunggu() {
        assertTimeoutPreemptively(Duration.ofSeconds(2), () -> {
            Thread threadPenarik = new Thread(() -> {
                try {
                    rekening.tarikDenganTunggu(50000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });

            Thread threadPenyetor = new Thread(() -> {
                try {
                    Thread.sleep(200);
                    rekening.setor(70000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });

            threadPenarik.start();
            threadPenyetor.start();

            threadPenarik.join();
            threadPenyetor.join();

            assertEquals(20000, rekening.getSaldo(),
                    "Thread penarik harus menunggu penyetor, lalu saldo tersisa 20000");
        });
    }
    
    // LATIHAN MANDIRI 3A: Pengujian transfer paralel dua rekening secara bersamaan
    @Test
    @DisplayName("Skenario 5: Transfer paralel dua rekening bersamaan tanpa deadlock & saldo konsisten")
    void testTransferParalel() throws InterruptedException {
        // Membuat dua rekening dengan masing-masing saldo awal 100.000 (Total = 200.000)
        RekeningBank rekeningA = new RekeningBank(100000);
        RekeningBank rekeningB = new RekeningBank(100000);

        int jumlahTransaksi = 100;
        ExecutorService executor = Executors.newFixedThreadPool(20);
        CountDownLatch latch = new CountDownLatch(jumlahTransaksi * 2);

        // Menjalankan 100 transfer dari A ke B dan 100 transfer dari B ke A secara bersamaan
        for (int i = 0; i < jumlahTransaksi; i++) {
            executor.submit(() -> {
                try {
                    rekeningA.transfer(rekeningB, 500);
                } finally {
                    latch.countDown();
                }
            });

            executor.submit(() -> {
                try {
                    rekeningB.transfer(rekeningA, 500);
                } finally {
                    latch.countDown();
                }
            });
        }

        // Menunggu semua thread transfer selesai dieksekusi
        latch.await();
        executor.shutdown();

        // Memastikan total saldo gabungan tetap 200.000 dan masing-masing kembali ke 100.000
        assertEquals(100000, rekeningA.getSaldo(), "Saldo Rekening A harus tetap 100000");
        assertEquals(100000, rekeningB.getSaldo(), "Saldo Rekening B harus tetap 100000");
    }

    // LATIHAN MANDIRI 3B: Pengujian penarikan dengan timeout ketika penyetor tidak datang
    @Test
    @DisplayName("Skenario 6: Timeout penarikan dana saat saldo tidak mencukupi")
    void testTarikDenganTungguTimeout() {
        // Rekening awal bersaldo 0, mencoba tarik 50.000 dengan batas tunggu 300 ms
        assertTimeoutPreemptively(Duration.ofSeconds(1), () -> {
            // Memastikan IllegalStateException dilempar setelah waktu tunggu habis
            assertThrows(IllegalStateException.class, () -> {
                rekening.tarikDenganTunggu(50000, 300);
            }, "Harus melempar IllegalStateException karena timeout dan saldo masih kurang");
        });
    }
}
