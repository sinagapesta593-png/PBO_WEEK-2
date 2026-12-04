package deepsea;

import deepsea.models.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== UTS PBO Deep-Sea Research Observatory System ===");
        System.out.print("Masukkan NIM: ");
        String nim = scanner.nextLine();
        System.out.print("Masukkan Nama: ");
        String nama = scanner.nextLine();
        System.out.println("NIM: " + nim + " | Nama: " + nama);
        System.out.println();

        System.out.println("Part 1: Input & Array");
        System.out.print("Masukkan jumlah data (N): ");
        int n = Integer.parseInt(scanner.nextLine());

        String[] arr1 = new String[n];
        String[] arr2 = new String[n];
        double[] arr3 = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Input Data ke-" + (i + 1));
            System.out.print("Nama Unit: ");
            arr1[i] = scanner.nextLine();
            System.out.print("Nakhoda/Operator: ");
            arr2[i] = scanner.nextLine();
            while (true) {
                try {
                    System.out.print("Kedalaman Maksimal (Meter): ");
                    double val = Double.parseDouble(scanner.nextLine());
                    if (val < 0) throw new DepthExceededException("Kedalaman Maksimal (Meter) tidak boleh negatif!");
                    arr3[i] = val;
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Error: Masukkan angka yang valid!");
                } catch (DepthExceededException e) {
                    System.out.println("Error: " + e.getMessage() + " Masukkan ulang.");
                }
            }
        }

        System.out.println("\nDaftar Data (Array Sederhana):");
        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + ". " + arr1[i] + " | " + arr2[i] + " | " + arr3[i]);
        }
        System.out.println();

        System.out.println("Part 2: Class & Object");
        SubmersibleUnit[] listObj = new SubmersibleUnit[n];
        try {
            for (int i = 0; i < n; i++) {
                listObj[i] = new SubmersibleUnit(arr1[i], arr2[i], arr3[i]);
            }
        } catch (DepthExceededException e) {
            System.out.println("Error Instansiasi: " + e.getMessage());
        }

        System.out.println("Daftar Objek SubmersibleUnit:");
        for (int i = 0; i < listObj.length; i++) {
            System.out.print((i + 1) + ". ");
            listObj[i].displayInfo();
        }
        System.out.println();

        System.out.println("Part 3: Inheritance & Encapsulation");
        MannedSubmersible item1 = null;
        AutonomousDrone item2 = null;
        try {
            item1 = new MannedSubmersible(arr1[0], arr2[0], arr3[0], 500.0, "PRO-SPEC");
            if (n > 1) {
                item2 = new AutonomousDrone(arr1[1], arr2[1], arr3[1], 120.0, "TYPE-ALPHA");
            } else {
                item2 = new AutonomousDrone("DEFAULT-SPEC", "AUTO-OPERATOR", 100.0, 80.0, "TYPE-BETA");
            }
        } catch (DepthExceededException e) {
            System.out.println("Error Inheritance: " + e.getMessage());
        }

        System.out.println("Detail MannedSubmersible:");
        System.out.println("ID: " + item1.getAttr1() + "; Jumlah Awak=" + item1.getChildAttr1() + "; Tekanan Kabin (Bar)=" + item1.getChildAttr2());

        System.out.println("Detail AutonomousDrone:");
        System.out.println("ID: " + item2.getAttr1() + "; Daya Baterai (kWh)=" + item2.getChildAttr1() + "; Frekuensi Sinyal (kHz)=" + item2.getChildAttr2());
        System.out.println();

        System.out.println("Part 4: Polymorphism Demo");
        OceanItem[] polyList = new OceanItem[2];
        polyList[0] = item1;
        polyList[1] = item2;

        System.out.println("Item 1: " + polyList[0].getClass().getSimpleName());
        System.out.println("Item 2: " + polyList[1].getClass().getSimpleName());

        for (OceanItem item : polyList) {
            System.out.println(item.infoItem());
        }
        System.out.println();

        System.out.println("Part 5: Exception Handling");
        System.out.println("Simulasi validasi input data interaktif:");

        boolean ok = false;
        while (!ok) {
            try {
                System.out.print("Input uji nilai (coba negatif): ");
                double testVal = Double.parseDouble(scanner.nextLine());
                if (testVal < 0) throw new DepthExceededException("Kedalaman Maksimal (Meter) tidak boleh negatif!");
                System.out.println("Data valid.");

                System.out.print("Input uji atribut spesifik (coba <= 0): ");
                double testAttr = Double.parseDouble(scanner.nextLine());
                if (testAttr <= 0) throw new DepthExceededException("Nilai spesifik harus lebih dari 0!");
                System.out.println("Data valid.");

                ok = true;
                System.out.println("Semua pengujian sistem berhasil dilewati tanpa error kritis.");
            } catch (NumberFormatException e) {
                System.out.println("Error: Format angka tidak valid!");
            } catch (DepthExceededException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("\n=== End of Program ===");
        scanner.close();
    }
}
