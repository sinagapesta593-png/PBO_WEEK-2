/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AbstractClass;

/**
 *
 * @author ADVAN
 */
public class SimulasiAbstraksi {
    public static void main(String[] args) {
        System.out.println("=== INI ABSTRACT CLASS ===");

        // PERCOBAAN 1: Menguji larangan instansiasi langsung abstract class
        // Baris di bawah ini sengaja di-comment karena akan menghasilkan error jika dijalankan:
        // KendaraanEkspedisi k = new KendaraanEkspedisi("BK 1234 DEL", 100);

        // PERCOBAAN 2: Instansiasi dari subclass konkret
        TrukBox fuso = new TrukBox("B 9081 TXT", 5000);
        fuso.infoKendaraan();
        fuso.angkutBarang("20 Unit Kulkas");

        System.out.println("--------------------------------------------------");

        MobilVan grandmax = new MobilVan("B 1122 KAA", 800);
        grandmax.infoKendaraan();
        grandmax.angkutBarang("50 Kotak Sepatu");


        // =========================================================
        // TANTANGAN EKSTRA POLIMORFISME
        // =========================================================
        System.out.println("\n=== TANTANGAN EKSTRA POLIMORFISME ===");

        // 1. Membuat array bertipe Abstract Parent Class (KendaraanEkspedisi[])
        KendaraanEkspedisi[] armada = new KendaraanEkspedisi[3];

        // 2. Mengisi array dengan objek-objek dari Subclass yang berbeda
        armada[0] = new TrukBox("B 8888 FUS", 10000);
        armada[1] = new MobilVan("B 7777 VAN", 1200);
        armada[2] = new TrukBox("BK 9999 DEL", 6000);

        // 3. Menggunakan satu for-loop untuk iterasi seluruh armada dan memanggil angkutBarang()
        // Terjadi Polimorfisme: Method angkutBarang() menyesuaikan dengan objek fisiknya masing-masing
        for (KendaraanEkspedisi kendaraan : armada) {
            kendaraan.infoKendaraan();
            kendaraan.angkutBarang("Paket Logistik LOGIX Express");
            System.out.println(); // Baris baru sebagai pemisah
        }
    }
}
