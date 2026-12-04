/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prak;

/**
 *
 * @author ADVAN
 */
abstract class Hewan {
    abstract void bergerak();
}

class Kucing extends Hewan {
    @Override
    void bergerak() {
        System.out.println("Kucing berjalan");
    }
}

class Burung extends Hewan {
    @Override
    void bergerak() {
        System.out.println("Burung terbang");
    }
}

public class Main {
    public static void main(String[] args) {
        Hewan h1 = new Kucing();
        Hewan h2 = new Burung();

        h1.bergerak();
        h2.bergerak();
    }
}
