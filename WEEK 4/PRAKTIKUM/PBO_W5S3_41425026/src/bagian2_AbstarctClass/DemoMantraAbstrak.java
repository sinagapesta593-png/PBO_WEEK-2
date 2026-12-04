/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bagian2_AbstarctClass;

/**
 *
 * @author ADVAN
 */
import java.util.*;

abstract class MantraAbstrak {

    private String nama;

    public MantraAbstrak(String nama) {
        this.nama = nama;
    }

    // Abstract method yang harus diimplementasikan oleh subclass
    public abstract void efek();

    // Method konkret
    public void ucapkan() {
        System.out.println("Mengucapkan mantra: " + nama);
    }
}

class Expelliarmus extends MantraAbstrak {

    public Expelliarmus() {
        super("Expelliarmus");
    }

    @Override
    public void efek() {
        System.out.println("Efek: Melucuti senjata lawan.");
    }
}

class ExpectoPatronum extends MantraAbstrak {

    public ExpectoPatronum() {
        super("Expecto Patronum");
    }

    @Override
    public void efek() {
        System.out.println("Efek: Memanggil Patronus untuk melawan Dementor.");
    }
}

// Mantra baru sesuai instruksi
class Lumos extends MantraAbstrak {

    public Lumos() {
        super("Lumos");
    }

    @Override
    public void efek() {
        System.out.println("Efek: Menerangi ujung tongkat.");
    }
}

public class DemoMantraAbstrak {

    public static void main(String[] args) {

        MantraAbstrak mantra1 = new Expelliarmus();
        MantraAbstrak mantra2 = new ExpectoPatronum();
        MantraAbstrak mantra3 = new Lumos();

        mantra1.ucapkan();
        mantra1.efek();

        mantra2.ucapkan();
        mantra2.efek();

        mantra3.ucapkan();
        mantra3.efek();
    }
}

/* 1. Apa yang terjadi jika kita tidak menggunakan annotation @Override? Apakah kode masih berjalan?
 *    JAWABAN: Kode TETAP BERJALAN dengan normal. Namun, penulisan @Override sangat direkomendasikan 
 *    karena berfungsi sebagai validasi kompilator untuk memastikan method benar-benar meng-override 
 *    method parent class, serta mencegah kesalahan penulisan nama method atau tipe parameter.
 * 
 * 2. Apa keuntungan menggunakan polymorphism dalam contoh ini?
 *    JAWABAN: Keuntungannya adalah Fleksibilitas dan Extensibility. Variabel bertipe superclass (Penyihir) 
 *    dapat merujuk ke objek subclass manapun (HarryPotter, Hermione, RonWeasley) dan memanggil method yang 
 *    sesuai secara dinamis pada saat runtime (Dynamic Method Binding).
 */
