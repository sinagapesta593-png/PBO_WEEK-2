/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package teoriw05;

/**
 *
 * @author ADVAN
 */
public class Payrollsystem {
    public static void main(String[] args) {
        // Referensi bertipe Employee = polimorfisme
        Employee e1 = new FullTimeEmployee("Budi", 5000000, 1000000);
        Employee e2 = new PartTimeEmployee("Sari", 80, 25000);

        Employee[] daftar = { e1, e2 };
        for (Employee e : daftar) {
            System.out.println(e.getName() + " : Rp" + e.calculateSalary());
        }

        // Soal 4: baris di bawah ERROR kompilasi karena Employee abstrak
        // Employee e3 = new Employee("Tes");
    }
}
