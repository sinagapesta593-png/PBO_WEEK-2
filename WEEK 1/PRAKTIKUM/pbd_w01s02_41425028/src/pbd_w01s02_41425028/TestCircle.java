/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbd_w01s02_41425028;

/**
 *
 * @author ADVAN
 */
public class TestCircle {
    public static void main(String[]agrs){
        Circle c1 = new Circle(2.0, "blue"); 
        /**c1.radius =10;*/
        System.out.println("Radius is " + c1.getRadius()   
            + " Color is " + c1.getColor()
            + " Area is " + c1.getArea());
           
            
        Circle c2 = new Circle(2.0);           
        System.out.println("Radius is " + c2.getRadius()
            + " Color is " + c2.getColor()
            + " Area is " + c2.getArea());
        
        Circle c3 = new Circle();              
        System.out.println("Radius is " + c3.getRadius()
            + " Color is " + c3.getColor()
            + " Area is " + c3.getArea());
        
    }   
}