/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Abstract_class;

/**
 *
 * @author Apostel M Simatupang
 */
// Abstract class tidak dapat dibuat object secara langsung
abstract class Hewan {
    abstract void bersuara();

    void tidur() {
        System.out.println("Hewan sedang tidur");
    }
}

class Kucing extends Hewan {
    @Override
    void bersuara() {
        System.out.println("Meong");
    }
}

class Anjing extends Hewan {
    @Override
    void bersuara() {
        System.out.println("Guk guk");
    }
}

public class HewanAbstract {
    public static void main(String[] args) {
        Hewan h1 = new Kucing();
        Hewan h2 = new Anjing();

        h1.bersuara();
        h1.tidur();

        h2.bersuara();
        h2.tidur();
    }
}
