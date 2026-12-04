/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.del.test;

/**
 *
 * @author ADVAN
 */
import id.ac.del.rental.VehicleRental; 
import id.ac.del.rental.Discountable; 

// Implementation 1: MemberDiscount (misal: Diskon 10%)
class MemberDiscount implements Discountable {
    @Override
    public double calculateDiscount(double amount) {
        return amount * 0.10;
    }
}

// Implementation 2: FlashSaleDiscount (misal: Diskon 25%)
class FlashSaleDiscount implements Discountable {
    @Override
    public double calculateDiscount(double amount) {
        return amount * 0.25;
    }
}

// Implementation 3: CorporateDiscount (misal: Diskon 15%)
class CorporateDiscount implements Discountable {
    @Override
    public double calculateDiscount(double amount) {
        return amount * 0.15;
    }
}
public class TestRental {
    public static void main(String[] args) { 
        VehicleRental v = new VehicleRental("BK 1234 DEL", 250000); 
        
        v.setPlateNumber("BK 1234 DEL");
        v.setRentalRatePerDay(250000);
        v.setRentalDays(7); 

        // Menggunakan Polimorfisme & Dependency Injection
        Discountable memberDiscount = new MemberDiscount();
        Discountable flashSaleDiscount = new FlashSaleDiscount();
        Discountable corporateDiscount = new CorporateDiscount();

        System.out.println("Total Biaya (Member Discount 10%): Rp" + v.getTotalCost(memberDiscount)); 
        System.out.println("Total Biaya (Flash Sale Discount 25%): Rp" + v.getTotalCost(flashSaleDiscount)); 
        System.out.println("Total Biaya (Corporate Discount 15%): Rp" + v.getTotalCost(corporateDiscount)); 
    }
}

/*
1) Analisis Kompilasi dan Hak Akses (Access Modifiers)

Saat TestRental.java dikompilasi, baris yang memicu compile-time error adalah:
- Baris B (v.rentalRatePerDay = -500000;): 
  Atribut rentalRatePerDay bertipe access modifier 'protected'. Atribut protected 
  hanya dapat diakses dari package yang sama (id.ac.del.rental) atau dari subclass 
  (kelas turunan). Karena TestRental berada di package berbeda (id.ac.del.test) dan 
  bukan turunan dari VehicleRental, maka baris ini menyebabkan compile error.

- Baris C (v.discountRate = 0.20;): 
  Atribut discountRate menggunakan akses 'default' (package-private). Akses default 
  hanya memperbolehkan pengaksesan dari kelas yang berada di dalam package yang sama. 
  Karena TestRental berada di package berbeda, akses ditolak dan memicu compile error.

Keterangan Baris Lainnya:
- Baris A (v.plateNumber = "";): BERHASIL, karena berstatus 'public' sehingga bisa 
  diakses dari mana saja.
- Baris D (v.setRentalDays(-7);): BERHASIL secara sintaksis kompilasi, karena metode 
  setRentalDays berstatus 'public'.

2) Kelemahan Integritas Data (Data Hiding & Validation)

i) Cacat Logika pada setRentalDays:
   Metode setter setRentalDays tidak memiliki validasi data (input validation). 
   Akibatnya, metode menerima nilai negatif (seperti -7 hari). Dalam dunia nyata, 
   durasi penyewaan kendaraan tidak pernah bernilai negatif.

ii) Penyebab Total Biaya Negatif & Cara Refaktorisasi:
    - Penyebab: Nilai rentalDays bernilai negatif (-7), sehingga perkalian 
      (rentalRatePerDay * rentalDays) menghasilkan nilai minus/negatif. Selain itu, 
      akses variabel masih terbuka (tidak ter-enkapsulasi sepenuhnya).
    - Cara Refaktorisasi:
      1. Terapkan prinsip Encapsulation dengan mengubah seluruh instance variable 
         (plateNumber, rentalRatePerDay, rentalDays, discountRate) menjadi private.
      2. Sediakan metode getter dan setter yang dilengkapi dengan logika validasi 
         (misalnya memastikannya bernilai >= 0) sebelum mengubah nilai atribut.

*/