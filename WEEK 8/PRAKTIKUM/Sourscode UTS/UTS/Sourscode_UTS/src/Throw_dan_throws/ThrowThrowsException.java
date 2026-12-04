/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Throw_dan_throws;

/**
 *
 * @author Apostel M Simatupang
 */
// Exception buatan sendiri
class SaldoTidakCukupException extends Exception {
    SaldoTidakCukupException(String pesan) {
        super(pesan);
    }
}

class Rekening {
    private double saldo = 100000;

    // throws memberi tahu bahwa method dapat menghasilkan exception
    void tarik(double jumlah) throws SaldoTidakCukupException {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah harus positif");
        }

        if (jumlah > saldo) {
            throw new SaldoTidakCukupException("Saldo tidak mencukupi");
        }

        saldo -= jumlah;
        System.out.println("Penarikan berhasil");
        System.out.println("Saldo: Rp" + saldo);
    }
}

public class ThrowThrowsException {
    public static void main(String[] args) {
        Rekening rekening = new Rekening();

        try {
            rekening.tarik(150000);
        } catch (SaldoTidakCukupException e) {
            System.out.println("Gagal: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Input salah: " + e.getMessage());
        }
    }
}
