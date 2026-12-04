package renewableenergy;

import renewableenergy.models.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== UTS PBO Eco-Energy Solar & Wind Plant System ===");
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
            System.out.print("Kode Pembangkit: ");
            arr1[i] = scanner.nextLine();
            System.out.print("Teknisi Utama: ");
            arr2[i] = scanner.nextLine();
            while (true) {
                try {
                    System.out.print("Kapasitas Output (KW): ");
                    double val = Double.parseDouble(scanner.nextLine());
                    if (val < 0) throw new GridOverloadException("Kapasitas Output (KW) tidak boleh negatif!");
                    arr3[i] = val;
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Error: Masukkan angka yang valid!");
                } catch (GridOverloadException e) {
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
        PowerGenerator[] listObj = new PowerGenerator[n];
        try {
            for (int i = 0; i < n; i++) {
                listObj[i] = new PowerGenerator(arr1[i], arr2[i], arr3[i]);
            }
        } catch (GridOverloadException e) {
            System.out.println("Error Instansiasi: " + e.getMessage());
        }

        System.out.println("Daftar Objek PowerGenerator:");
        for (int i = 0; i < listObj.length; i++) {
            System.out.print((i + 1) + ". ");
            listObj[i].displayInfo();
        }
        System.out.println();

        System.out.println("Part 3: Inheritance & Encapsulation");
        SolarPanelArray item1 = null;
        WindTurbineNode item2 = null;
        try {
            item1 = new SolarPanelArray(arr1[0], arr2[0], arr3[0], 500.0, "PRO-SPEC");
            if (n > 1) {
                item2 = new WindTurbineNode(arr1[1], arr2[1], arr3[1], 120.0, "TYPE-ALPHA");
            } else {
                item2 = new WindTurbineNode("DEFAULT-SPEC", "AUTO-OPERATOR", 100.0, 80.0, "TYPE-BETA");
            }
        } catch (GridOverloadException e) {
            System.out.println("Error Inheritance: " + e.getMessage());
        }

        System.out.println("Detail SolarPanelArray:");
        System.out.println("ID: " + item1.getAttr1() + "; Jumlah Panel=" + item1.getChildAttr1() + "; Sudut Kemiringan (Derajat)=" + item1.getChildAttr2());

        System.out.println("Detail WindTurbineNode:");
        System.out.println("ID: " + item2.getAttr1() + "; Kecepatan Angin (m/s)=" + item2.getChildAttr1() + "; Panjang Bilah (Meter)=" + item2.getChildAttr2());
        System.out.println();

        System.out.println("Part 4: Polymorphism Demo");
        EnergyItem[] polyList = new EnergyItem[2];
        polyList[0] = item1;
        polyList[1] = item2;

        System.out.println("Item 1: " + polyList[0].getClass().getSimpleName());
        System.out.println("Item 2: " + polyList[1].getClass().getSimpleName());

        for (EnergyItem item : polyList) {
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
                if (testVal < 0) throw new GridOverloadException("Kapasitas Output (KW) tidak boleh negatif!");
                System.out.println("Data valid.");

                System.out.print("Input uji atribut spesifik (coba <= 0): ");
                double testAttr = Double.parseDouble(scanner.nextLine());
                if (testAttr <= 0) throw new GridOverloadException("Nilai spesifik harus lebih dari 0!");
                System.out.println("Data valid.");

                ok = true;
                System.out.println("Semua pengujian sistem berhasil dilewati tanpa error kritis.");
            } catch (NumberFormatException e) {
                System.out.println("Error: Format angka tidak valid!");
            } catch (GridOverloadException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("\n=== End of Program ===");
        scanner.close();
    }
}
