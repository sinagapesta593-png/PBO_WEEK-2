/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package teoriw05;

/**
 *
 * @author ADVAN
 */

// Abstract class: blueprint untuk semua jenis karyawan
public abstract class Employee {
    protected String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Method abstrak: cara hitung gaji ditentukan oleh subclass
    public abstract double calculateSalary();
}
