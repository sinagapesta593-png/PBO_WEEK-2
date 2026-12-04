/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bagianB.SistemvalidasiNilaiMahasiswa;

/**
 *
 * @author ADVAN
 */

public class StudentGrade {
    private String nim;
    private String nama;
    private double nilaiKuis;
    private double nilaiUTS;
    private String gradeHuruf;

    // Constructor
    public StudentGrade(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.nilaiKuis = 0.0;
        this.nilaiUTS = 0.0;
        hitungsGradeHuruf();
        System.out.println("[Registrasi] Berhasil mendaftarkan mahasiswa: " + nim + " - " + nama);
    }

    // Getter (read-only) untuk NIM dan Nama
    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    // Setter dengan validasi untuk Nilai Kuis
    public void setNilaiKuis(double nilaiKuis) {
        if (nilaiKuis < 0.0 || nilaiKuis > 100.0) {
            System.out.println("[Error] Nilai kuis tidak valid: " + nilaiKuis + " (Harus antara 0 - 100)");
        } else {
            this.nilaiKuis = nilaiKuis;
            System.out.println("[Update] Nilai kuis berhasil diubah menjadi: " + nilaiKuis);
            hitungsGradeHuruf();
        }
    }

    public double getNilaiKuis() {
        return nilaiKuis;
    }

    // Setter dengan validasi untuk Nilai UTS
    public void setNilaiUTS(double nilaiUTS) {
        if (nilaiUTS < 0.0 || nilaiUTS > 100.0) {
            System.out.println("[Error] Nilai UTS tidak valid: " + nilaiUTS + " (Harus antara 0 - 100)");
        } else {
            this.nilaiUTS = nilaiUTS;
            System.out.println("[Update] Nilai UTS berhasil diubah menjadi: " + nilaiUTS);
            hitungsGradeHuruf();
        }
    }

    public double getNilaiUTS() {
        return nilaiUTS;
    }

    // Getter (read-only) untuk Grade Huruf
    public String getGradeHuruf() {
        return gradeHuruf;
    }

    // Hitung Nilai Akhir (40% Kuis + 60% UTS)
    public double hitungNilaiAkhir() {
        return (0.40 * nilaiKuis) + (0.60 * nilaiUTS);
    }

    // Internal private method untuk kalkulasi grade huruf otomatis
    private void hitungsGradeHuruf() {
        double nilaiAkhir = hitungNilaiAkhir();
        if (nilaiAkhir >= 85) {
            this.gradeHuruf = "A";
        } else if (nilaiAkhir >= 75) {
            this.gradeHuruf = "B";
        } else if (nilaiAkhir >= 65) {
            this.gradeHuruf = "C";
        } else if (nilaiAkhir >= 50) {
            this.gradeHuruf = "D";
        } else {
            this.gradeHuruf = "E";
        }
    }

    // Cetak Kartu Hasil Studi
    public void cetakLaporan() {
        System.out.println("=== KARTU HASIL STUDI ===");
        System.out.println("NIM         : " + nim);
        System.out.println("Nama        : " + nama);
        System.out.println("Nilai Kuis  : " + nilaiKuis);
        System.out.println("Nilai UTS   : " + nilaiUTS);
        System.out.println("Nilai Akhir : " + hitungNilaiAkhir());
        System.out.println("Grade Huruf : " + gradeHuruf);
    }
}

// Cukup hapus 'public' di sini
class Main {
    public static void main(String[] args) {
        StudentGrade mhs = new StudentGrade("11425001", "Marsha");
        mhs.setNilaiKuis(110.0);
        mhs.setNilaiKuis(85.0);
        mhs.setNilaiUTS(90.0);
        
        System.out.println();
        mhs.cetakLaporan();
    }
}