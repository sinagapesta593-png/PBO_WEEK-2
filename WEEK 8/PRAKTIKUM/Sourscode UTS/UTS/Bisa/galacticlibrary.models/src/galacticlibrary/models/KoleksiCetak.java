/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package galacticlibrary.models;

/**
 *
 * @author Apostel M Simatupang
 */
 

public class KoleksiCetak extends Koleksi {
    private int jumlahHalaman;
    private double beratGram;

    public KoleksiCetak(String judul, String penulis, double harga, int jumlahHalaman, double beratGram) throws InvalidDataException {
        super(judul, penulis, harga);
        setJumlahHalaman(jumlahHalaman);
        setBeratGram(beratGram);
    }

    public int getJumlahHalaman() {
        return jumlahHalaman;
    }

    public void setJumlahHalaman(int jumlahHalaman) throws InvalidDataException {
        if (jumlahHalaman <= 0) {
            throw new InvalidDataException("Jumlah halaman harus lebih dari 0!");
        }
        this.jumlahHalaman = jumlahHalaman;
    }

    public double getBeratGram() {
        return beratGram;
    }

    public void setBeratGram(double beratGram) throws InvalidDataException {
        if (beratGram <= 0) {
            throw new InvalidDataException("Berat harus lebih dari 0!");
        }
        this.beratGram = beratGram;
    }

    @Override
    public void infoItem() {
        System.out.printf("%s | Halaman=%d | Berat=%.0fg%n", getJudul(), jumlahHalaman, beratGram);
    }
}
