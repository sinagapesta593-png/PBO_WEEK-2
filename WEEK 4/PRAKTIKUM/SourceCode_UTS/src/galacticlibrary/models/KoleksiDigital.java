/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package galacticlibrary.models;

/**
 *
 * @author Apostel M Simatupang
 */
 

public class KoleksiDigital extends Koleksi {
    private double ukuranFileMB;
    private String formatFile;

    public KoleksiDigital(String judul, String penulis, double harga, double ukuranFileMB, String formatFile) throws InvalidDataException {
        super(judul, penulis, harga);
        setUkuranFileMB(ukuranFileMB);
        setFormatFile(formatFile);
    }

    public double getUkuranFileMB() {
        return ukuranFileMB;
    }

    public void setUkuranFileMB(double ukuranFileMB) throws InvalidDataException {
        if (ukuranFileMB <= 0) {
            throw new InvalidDataException("Ukuran file harus lebih dari 0!");
        }
        this.ukuranFileMB = ukuranFileMB;
    }

    public String getFormatFile() {
        return formatFile;
    }

    public void setFormatFile(String formatFile) throws InvalidDataException {
        if (formatFile == null || formatFile.trim().isEmpty()) {
            throw new InvalidDataException("Format file tidak boleh kosong!");
        }
        this.formatFile = formatFile;
    }

    @Override
    public void infoItem() {
        System.out.printf("%s | Ukuran=%.0fMB | Format=%s%n", getJudul(), ukuranFileMB, formatFile);
    }
}