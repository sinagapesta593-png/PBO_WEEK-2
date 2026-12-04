/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package teoriw05;

/**
 *
 * @author ADVAN
 */
// Gaji = basicSalary + allowance
public class FullTimeEmployee extends Employee {
    private double basicSalary;
    private double allowance;

    public FullTimeEmployee(String name, double basicSalary, double allowance) {
        super(name);
        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + allowance;
    }
}
