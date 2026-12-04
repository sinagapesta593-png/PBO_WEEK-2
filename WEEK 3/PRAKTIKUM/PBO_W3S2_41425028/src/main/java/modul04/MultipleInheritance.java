/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul04;

/**
 *
 * @author ADVAN
 */


public class MultipleInheritance 
     implements LandVehicle, WaterVehicle {

    public static void main(String[] args) {

        MultipleInheritance obj =
                new MultipleInheritance();

        obj.landInfo();
        obj.waterInfo();
        }
    }
