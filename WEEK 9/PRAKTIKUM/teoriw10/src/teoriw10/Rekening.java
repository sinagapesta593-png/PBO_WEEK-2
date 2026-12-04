/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package teoriw10;

/**
 *
 * @author ADVAN
 */
public class Rekening {
    private final String nomor;
    private double saldo;
    public Rekening(String nomor, double saldoAwal) {
        if (saldoAwal < 0) throw new IllegalArgumentException("...");
        this.nomor = nomor; this.saldo = saldoAwal;
    }
    public synchronized void setor(double j) {
        if (j <= 0) throw new IllegalArgumentException("...");
        saldo += j;
    }
    public synchronized void tarik(double j) {
        if (j <= 0) throw new IllegalArgumentException("...");
        if (j > saldo)
            throw new IllegalStateException("Saldo tidak cukup");
        saldo -= j;
    }
    public synchronized double getSaldo() { return saldo; }
}
