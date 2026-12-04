/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul04;

/**
 *
 * @author ADVAN
 */

class Vehicle {

    Vehicle() {
        System.out.println("This is a Vehicle");
    }
}

class Car extends Vehicle {

    Car() {
        System.out.println("This Vehicle is Car");
    }
}

public class SingleInheritance {
     public static void main(String[] args) {

        Car obj = new Car();
    }
    
}
