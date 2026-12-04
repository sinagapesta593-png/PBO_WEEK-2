/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interface;

/**
 *
 * @author Apostel M Simatupang
 */
// Interface berisi kontrak method
interface Pembayaran {
    void bayar(double jumlah);
}

class PembayaranTunai implements Pembayaran {
    @Override
    public void bayar(double jumlah) {
        System.out.println("Pembayaran tunai: Rp" + jumlah);
    }
}

class PembayaranDigital implements Pembayaran {
    @Override
    public void bayar(double jumlah) {
        System.out.println("Pembayaran digital: Rp" + jumlah);
    }
}

public class PembayaranInterface {
    public static void main(String[] args) {
        Pembayaran p1 = new PembayaranTunai();
        Pembayaran p2 = new PembayaranDigital();

        p1.bayar(50000);
        p2.bayar(75000);
    }
}
