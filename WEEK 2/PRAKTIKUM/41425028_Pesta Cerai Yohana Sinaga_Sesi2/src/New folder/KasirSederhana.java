
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADVAN
 */
public class KasirSederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data barang
        System.out.print("Masukkan nama barang: ");
        String namaBarang = input.nextLine();

        System.out.print("Masukkan harga barang: ");
        double hargaBarang = input.nextDouble();

        System.out.print("Masukkan jumlah beli: ");
        int jumlahBeli = input.nextInt();

        // Menghitung total belanja awal
        double totalSebelumDiskon = hargaBarang * jumlahBeli;
        double diskon = 0;

        // Jika total belanja >= 100.000, diskon 10%
        if (totalSebelumDiskon >= 100000) {
            diskon = totalSebelumDiskon * 0.10;
        }

        double totalBayar = totalSebelumDiskon - diskon;

        // Menampilkan rincian transaksi
        System.out.println("Total sebelum diskon: " + (long) totalSebelumDiskon);
        System.out.println("Diskon: " + (long) diskon);
        System.out.println("Total bayar: " + (long) totalBayar);
    }
}
    

