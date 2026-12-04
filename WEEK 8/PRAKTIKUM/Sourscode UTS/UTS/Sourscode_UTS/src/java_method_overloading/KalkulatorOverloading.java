/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package java_method_overloading;

/**
 *
 * @author Apostel M Simatupang
 */
// Overloading: nama method sama, parameter berbeda
public class KalkulatorOverloading {

    int tambah(int a, int b) {
        return a + b;
    }

    int tambah(int a, int b, int c) {
        return a + b + c;
    }

    double tambah(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        KalkulatorOverloading k = new KalkulatorOverloading();

        System.out.println(k.tambah(10, 20));
        System.out.println(k.tambah(10, 20, 30));
        System.out.println(k.tambah(2.5, 3.5));
    }
}