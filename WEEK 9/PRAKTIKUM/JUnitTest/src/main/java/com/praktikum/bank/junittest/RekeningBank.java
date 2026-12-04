/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.praktikum.bank.junittest;

/**
 *
 * @author ADVAN
 */
public class RekeningBank {
    /*
    private int saldo;

    public RekeningBank(int saldoAwal) {
        this.saldo = saldoAwal;
    }

    public synchronized void setor(int jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah setor harus lebih dari 0");
        }
        int saldoSementara = this.saldo;
        try {
            Thread.sleep(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        this.saldo = saldoSementara + jumlah;

        notifyAll();
    }

    public synchronized void tarikDenganTunggu(int jumlah) throws InterruptedException {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah tarik harus lebih dari 0");
        }

        while (this.saldo < jumlah) {
            wait();
        }

        this.saldo -= jumlah;
    }

    public synchronized int getSaldo() {
        return saldo;
    } 
     */
    
    private int saldo;

    public RekeningBank(int saldoAwal) {
        this.saldo = saldoAwal;
    }
    
    public synchronized void setor(int jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah setor harus lebih dari 0");
        }
        int saldoSementara = this.saldo;
        try {
            Thread.sleep(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        this.saldo = saldoSementara + jumlah;

        notifyAll();
    }

    public synchronized void tarikDenganTunggu(int jumlah) throws InterruptedException {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah tarik harus lebih dari 0");
        }

        while (this.saldo < jumlah) {
            wait();
        }

        this.saldo -= jumlah;
    }

    public synchronized int getSaldo() {
        return saldo;
    }
    
    // LATIHAN MANDIRI 1: Method transfer antar rekening yang aman dari race condition & deadlock
    public void transfer(RekeningBank tujuan, int jumlah) {
        // Validasi rekening tujuan tidak boleh kosong
        if (tujuan == null) {
            throw new IllegalArgumentException("Rekening tujuan tidak boleh null");
        }
        // Validasi tidak boleh transfer ke rekening sendiri
        if (this == tujuan) {
            throw new IllegalArgumentException("Tidak dapat mentransfer ke rekening yang sama");
        }
        // Validasi jumlah transfer harus positif
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah transfer harus lebih dari 0");
        }

        // Menentukan urutan penguncian (lock ordering) menggunakan identityHashCode 
        // untuk mencegah deadlock saat dua rekening saling mentransfer bersamaan
        RekeningBank lockPertama = System.identityHashCode(this) < System.identityHashCode(tujuan) ? this : tujuan;
        RekeningBank lockKedua = System.identityHashCode(this) < System.identityHashCode(tujuan) ? tujuan : this;

        // Mengunci kedua objek secara berurutan agar thread-safe
        synchronized (lockPertama) {
            synchronized (lockKedua) {
                // Memastikan saldo pengirim mencukupi
                if (this.saldo < jumlah) {
                    throw new IllegalStateException("Saldo pengirim tidak mencukupi untuk transfer");
                }
                
                // Melakukan pemindahan saldo secara atomik
                this.saldo -= jumlah;
                tujuan.saldo += jumlah;
                
                // Memberi sinyal ke thread lain yang menunggu di rekening tujuan
                tujuan.notifyAll();
            }
        }
    }
    
    // LATIHAN MANDIRI 2: Penarikan dana dengan batas waktu (timeout) menggunakan wait(timeoutMillis)
    public synchronized void tarikDenganTunggu(int jumlah, long timeoutMillis) throws InterruptedException {
        // Validasi jumlah penarikan harus lebih dari 0
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah tarik harus lebih dari 0");
        }
        // Validasi timeout harus positif
        if (timeoutMillis <= 0) {
            throw new IllegalArgumentException("Timeout harus lebih dari 0");
        }

        // Menghitung batas waktu akhir sistem
        long batasWaktu = System.currentTimeMillis() + timeoutMillis;
        long sisaWaktu = timeoutMillis;

        // Perulangan menunggu selama saldo belum cukup dan sisa waktu masih ada
        while (this.saldo < jumlah && sisaWaktu > 0) {
            wait(sisaWaktu); // Menunggu maksimal selama sisa waktu
            sisaWaktu = batasWaktu - System.currentTimeMillis(); // Hitung ulang sisa waktu setelah bangun
        }

        // Jika waktu habis tapi saldo tetap kurang, lempar exception
        if (this.saldo < jumlah) {
            throw new IllegalStateException("Waktu tunggu habis (timeout): Saldo tidak mencukupi untuk penarikan.");
        }

        // Jika saldo cukup sebelum waktu habis, kurangi saldo
        this.saldo -= jumlah;
    }
}
