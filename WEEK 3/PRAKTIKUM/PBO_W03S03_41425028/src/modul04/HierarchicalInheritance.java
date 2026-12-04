/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul04;

/**
 *
 * @author ADVAN
 */


class VehicleHierarchical {

    VehicleHierarchical() {
        System.out.println("This is a Vehicle");
    }
}

class CarHierarchical extends VehicleHierarchical {

    CarHierarchical() {
        System.out.println("This Vehicle is Car");
    }
}

class Bus extends VehicleHierarchical {

    Bus() {
        System.out.println("This Vehicle is Bus");
    }
}
public class HierarchicalInheritance {
     public static void main(String[] args) {

        CarHierarchical obj1 = new CarHierarchical();

        Bus obj2 = new Bus();
    }
}
