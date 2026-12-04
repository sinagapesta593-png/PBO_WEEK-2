/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Pegawai;

/**
 *
 * @author Apostel M Simatupang
 */
// Pegawai tetap memiliki gaji bulanan
public class PegawaiTetap extends Pegawai {
    private double gajiBulanan;

    public PegawaiTetap(String nama, double gajiBulanan) {
        super(nama);
        this.gajiBulanan = gajiBulanan;
    }

    @Override
    public double hitungGaji() {
        return gajiBulanan;
    }
}
