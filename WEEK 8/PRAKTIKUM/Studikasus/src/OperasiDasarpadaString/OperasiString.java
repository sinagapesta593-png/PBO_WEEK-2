/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package OperasiDasarpadaString;

/**
 *
 * @author ADVAN
 */
public class OperasiString {
    public static void main(String[] args) {
        // 1. Konkatenasi (Penggabungan String)
        String teks1 = "Del ";
        String teks2 = "Institute";
        String hasilConcat = teks1.concat(teks2); // Menggunakan method .concat()[cite: 1]
        String hasilPlus = "Del " + "Institute";    // Menggunakan operator '+'[cite: 1]
        
        System.out.println("--- 1. Konkatenasi ---");
        System.out.println("Hasil concat(): " + hasilConcat);
        System.out.println("Hasil operator '+': " + hasilPlus);

        // 2. Sub-string (Mengambil sebagian string)
        String kata = "DelInstitute";
        String hasilSub = kata.substring(3, 9); // Mengambil dari indeks 3 sampai sebelum indeks 9[cite: 1]
        
        System.out.println("\n--- 2. Sub-string ---");
        System.out.println("Original: " + kata);
        System.out.println("Hasil substring(3, 9): " + hasilSub);

        // 3. Perbandingan String
        String s1 = "del";
        String s2 = "DEL";
        
        System.out.println("\n--- 3. Perbandingan ---");
        System.out.println("s1.equals(s2): " + s1.equals(s2));         // Memperhatikan besar/kecil huruf[cite: 1]
        System.out.println("s1.equalsIgnoreCase(s2): " + s1.equalsIgnoreCase(s2)); // Mengabaikan besar/kecil huruf[cite: 1]

        // 4. Case Conversion (Pengubahan Huruf Besar/Kecil)
        String kampus = "del";
        
        System.out.println("\n--- 4. Case Conversion ---");
        System.out.println("toUpperCase(): " + kampus.toUpperCase()); // Mengubah ke huruf besar[cite: 1]
        System.out.println("toLowerCase(): " + kampus.toLowerCase()); // Mengubah ke huruf kecil[cite: 1]

        // 5. Parsing (Mengubah String menjadi angka/integer)
        String angkaStr = "123";
        int hasilParse = Integer.parseInt(angkaStr); // Mengubah teks "123" menjadi int[cite: 1]
        
        System.out.println("\n--- 5. Parsing ---");
        System.out.println("String awal: " + angkaStr);
        System.out.println("Hasil Integer.parseInt(): " + hasilParse + " (tipe data int)");

        // 6. Casting ke String (Mengubah angka menjadi String)
        int angkaInt = 123;
        String hasilCasting = String.valueOf(angkaInt); // Mengubah int 123 menjadi teks "123"[cite: 1]
        
        System.out.println("\n--- 6. Casting ke String ---");
        System.out.println("Angka awal: " + angkaInt);
        System.out.println("Hasil String.valueOf(): \"" + hasilCasting + "\" (tipe data String)");
    } 
}
