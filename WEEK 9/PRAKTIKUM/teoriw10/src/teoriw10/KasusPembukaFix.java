/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package teoriw10;

/**
 *
 * @author ADVAN
 */
class Rekening {
    private double saldo;

    // Tambahkan synchronized agar method ini aman diakses banyak thread secara bersamaan
    synchronized void setor(double jumlah) {
        saldo += jumlah;
    }

    synchronized double getSaldo() {
        return saldo;
    }
}

public class KasusPembukaFix {
    public static void main(String[] args) throws InterruptedException {
        Rekening r = new Rekening();
        Thread[] nasabah = new Thread[4];

        for (int k = 0; k < 4; k++) {
            nasabah[k] = new Thread(() -> {
                for (int i = 0; i < 100_000; i++) {
                    r.setor(1);
                }
            });
            nasabah[k].start();
        }

        // Menunggu semua thread nasabah selesai bekerja
        for (Thread t : nasabah) {
            t.join();
        }

        System.out.println("Saldo akhir: " + r.getSaldo());
        System.out.println("Seharusnya : 400000.0");
    }
}
