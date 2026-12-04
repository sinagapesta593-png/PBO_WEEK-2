/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul1;

/**
 *
 * @author ADVAN
 */
// Abstract class Animal
abstract class Animal {
    // Abstract method: harus diimplementasikan oleh subclass
    abstract void suara();

    // Concrete method: bisa langsung digunakan oleh subclass
    void tidur() {
        System.out.println("Semua hewan sedang tidur");
    }
}

// Subclass Kucing yang meng-override suara()
class Kucing extends Animal {
    @Override
    void suara() {
        System.out.println("Kucing: Meow!");
    }
    
    void bernafas() {
        System.out.println("Semua hewan sedang Bernafas");
    }
}


// Main class untuk menjalankan program
public class Main {
    public static void main(String[] args) {
        // Polymorphism: Animal bisa merujuk ke Kucing
        Animal kucing = new Kucing();

        kucing.suara(); // Memanggil implementasi suara() dari Kucing
        kucing.tidur(); // Memanggil method tidur() dari Animal
    }
}