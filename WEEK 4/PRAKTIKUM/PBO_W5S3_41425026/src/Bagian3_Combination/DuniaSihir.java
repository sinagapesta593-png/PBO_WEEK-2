/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bagian3_Combination;

/**
 *
 * @author ADVAN
 */
import java.util.*;

import java.util.ArrayList;
import java.util.List;

abstract class Mantra {

    private String nama;

    public Mantra(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    // Abstract method untuk efek mantra
    public abstract void efek();
}

class Expelliarmus extends Mantra {

    public Expelliarmus() {
        super("Expelliarmus");
    }

    @Override
    public void efek() {
        System.out.println("Melucuti senjata lawan!");
    }
}

class ExpectoPatronum extends Mantra {

    public ExpectoPatronum() {
        super("Expecto Patronum");
    }

    @Override
    public void efek() {
        System.out.println("Memanggil Patronus!");
    }
}

class Lumos extends Mantra {

    public Lumos() {
        super("Lumos");
    }

    @Override
    public void efek() {
        System.out.println("Menerangi ujung tongkat!");
    }
}

class Penyihir {

    private String nama;
    private List<Mantra> mantraList;

    public Penyihir(String nama) {
        this.nama = nama;
        this.mantraList = new ArrayList<>();
    }

    public void belajarMantra(Mantra mantra) {
        mantraList.add(mantra);
        System.out.println(nama + " belajar mantra: " + mantra.getNama());
    }

    public void ucapkanMantra(String namaMantra) {

        for (Mantra mantra : mantraList) {

            if (mantra.getNama().equals(namaMantra)) {

                System.out.println(nama + " mengucapkan: " + mantra.getNama());
                mantra.efek();
                return;
            }
        }

        System.out.println(nama + " belum belajar mantra " + namaMantra);
    }

    // Method untuk mengucapkan semua mantra yang sudah dipelajari
    public void ucapkanSemuaMantra() {

        System.out.println(nama + " mengucapkan semua mantra:");

        for (Mantra mantra : mantraList) {

            System.out.println(nama + " mengucapkan: " + mantra.getNama());
            mantra.efek();
        }
    }
}

public class DuniaSihir {

    public static void main(String[] args) {

        Penyihir harry = new Penyihir("Harry Potter");

        Mantra expelliarmus = new Expelliarmus();
        Mantra expectoPatronum = new ExpectoPatronum();

        harry.belajarMantra(expelliarmus);
        harry.belajarMantra(expectoPatronum);

        harry.ucapkanMantra("Expelliarmus");
        harry.ucapkanMantra("Expecto Patronum");
        harry.ucapkanMantra("Lumos");

        // Menambahkan mantra Lumos
        Mantra lumos = new Lumos();
        harry.belajarMantra(lumos);
        harry.ucapkanMantra("Lumos");

        // Mengucapkan semua mantra yang sudah dipelajari
        harry.ucapkanSemuaMantra();
    }
}

/* 1. Bagaimana polymorphism dan abstract class bekerja sama dalam contoh ini?
 *    JAWABAN: Abstract class (Mantra) menyediakan kontrak/kerangka umum melalui method abstrak efek(). 
 *    Polymorphism memungkinkan kelas Penyihir menyimpan seluruh objek turunan Mantra dalam satu list 
 *    (List<Mantra>) dan memanggil method efek() tanpa peduli tipe spesifik mantra tersebut.
 * 
 * 2. Apa yang akan terjadi jika kita menambahkan mantra baru tanpa mengubah kelas Penyihir? Apakah mudah?
 *    JAWABAN: Sangat MUDAH. Kita cukup membuat class baru yang extends Mantra (misal: AvadaKedavra). 
 *    Kelas Penyihir TIDAK PERLU DIUBAH SAMA SEKALI karena Penyihir bergantung pada tipe abstrak Mantra, 
 *    bukan kelas konkret spesifik (memenuhi Loose Coupling & Open/Closed Principle).
 */
