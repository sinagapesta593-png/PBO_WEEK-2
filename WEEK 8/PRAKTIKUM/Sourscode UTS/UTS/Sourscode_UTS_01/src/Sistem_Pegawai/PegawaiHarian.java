/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistem_Pegawai;

/**
 *
 * @author Apostel M Simatupang
 */
// Pegawai harian dibayar berdasarkan jumlah hari kerja
public class PegawaiHarian extends Pegawai {
    private int hariKerja;
    private double upahPerHari;

    public PegawaiHarian(String nama, int hariKerja, double upahPerHari) {
        super(nama);
        this.hariKerja = hariKerja;
        this.upahPerHari = upahPerHari;
    }

    @Override
    public double hitungGaji() {
        return hariKerja * upahPerHari;
    }
}
