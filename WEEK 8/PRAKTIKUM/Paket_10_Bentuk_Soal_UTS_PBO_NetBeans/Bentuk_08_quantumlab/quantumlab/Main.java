package quantumlab;

import quantumlab.models.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== UTS PBO Quantum Computing Lab Research System ===");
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
            System.out.print("ID Prosesor: ");
            arr1[i] = scanner.nextLine();
            System.out.print("Riset Utama: ");
            arr2[i] = scanner.nextLine();
            while (true) {
                try {
                    System.out.print("Jumlah Qubit: ");
                    double val = Double.parseDouble(scanner.nextLine());
                    if (val < 0) throw new DecoherenceException("Jumlah Qubit tidak boleh negatif!");
                    arr3[i] = val;
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Error: Masukkan angka yang valid!");
                } catch (DecoherenceException e) {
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
        ProcessorUnit[] listObj = new ProcessorUnit[n];
        try {
            for (int i = 0; i < n; i++) {
                listObj[i] = new ProcessorUnit(arr1[i], arr2[i], arr3[i]);
            }
        } catch (DecoherenceException e) {
            System.out.println("Error Instansiasi: " + e.getMessage());
        }

        System.out.println("Daftar Objek ProcessorUnit:");
        for (int i = 0; i < listObj.length; i++) {
            System.out.print((i + 1) + ". ");
            listObj[i].displayInfo();
        }
        System.out.println();

        System.out.println("Part 3: Inheritance & Encapsulation");
        CryoProcessor item1 = null;
        OpticalQuantumUnit item2 = null;
        try {
            item1 = new CryoProcessor(arr1[0], arr2[0], arr3[0], 500.0, "PRO-SPEC");
            if (n > 1) {
                item2 = new OpticalQuantumUnit(arr1[1], arr2[1], arr3[1], 120.0, "TYPE-ALPHA");
            } else {
                item2 = new OpticalQuantumUnit("DEFAULT-SPEC", "AUTO-OPERATOR", 100.0, 80.0, "TYPE-BETA");
            }
        } catch (DecoherenceException e) {
            System.out.println("Error Inheritance: " + e.getMessage());
        }

        System.out.println("Detail CryoProcessor:");
        System.out.println("ID: " + item1.getAttr1() + "; Suhu Operasional (MilliKelvin)=" + item1.getChildAttr1() + "; Tekanan Vakum (Pa)=" + item1.getChildAttr2());

        System.out.println("Detail OpticalQuantumUnit:");
        System.out.println("ID: " + item2.getAttr1() + "; Panjang Gelombang Laser (nm)=" + item2.getChildAttr1() + "; Jenis Foton=" + item2.getChildAttr2());
        System.out.println();

        System.out.println("Part 4: Polymorphism Demo");
        QuantumNode[] polyList = new QuantumNode[2];
        polyList[0] = item1;
        polyList[1] = item2;

        System.out.println("Item 1: " + polyList[0].getClass().getSimpleName());
        System.out.println("Item 2: " + polyList[1].getClass().getSimpleName());

        for (QuantumNode item : polyList) {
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
                if (testVal < 0) throw new DecoherenceException("Jumlah Qubit tidak boleh negatif!");
                System.out.println("Data valid.");

                System.out.print("Input uji atribut spesifik (coba <= 0): ");
                double testAttr = Double.parseDouble(scanner.nextLine());
                if (testAttr <= 0) throw new DecoherenceException("Nilai spesifik harus lebih dari 0!");
                System.out.println("Data valid.");

                ok = true;
                System.out.println("Semua pengujian sistem berhasil dilewati tanpa error kritis.");
            } catch (NumberFormatException e) {
                System.out.println("Error: Format angka tidak valid!");
            } catch (DecoherenceException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("\n=== End of Program ===");
        scanner.close();
    }
}
