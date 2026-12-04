/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.del.rental;

/**
 *
 * @author ADVAN
 */
public class VehicleRental {
    private String plateNumber; 
    private double rentalRatePerDay; 
    private int rentalDays; 

    public VehicleRental(String plateNumber, double rate) { 
        this.plateNumber = plateNumber; 
        setRentalRatePerDay(rate);
    } 

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setRentalRatePerDay(double rate) {
        if (rate >= 0) {
            this.rentalRatePerDay = rate;
        } else {
            System.err.println("Error: Tarif sewa tidak boleh negatif.");
        }
    }

    public double getRentalRatePerDay() {
        return rentalRatePerDay;
    }

    public void setRentalDays(int days) { 
        if (days >= 0) {
            this.rentalDays = days; 
        } else {
            System.err.println("Error: Jumlah hari sewa tidak boleh negatif.");
        }
    } 

    public int getRentalDays() {
        return rentalDays;
    }

    // Nomor 3 (ii): getTotalCost menerima parameter bertipe Discountable
    public double getTotalCost(Discountable discount) { 
        double grossCost = rentalRatePerDay * rentalDays;
        if (discount != null) {
            return grossCost - discount.calculateDiscount(grossCost);
        }
        return grossCost;
    }
}
