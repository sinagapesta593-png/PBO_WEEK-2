package smartfarm;

import smartfarm.models.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== UTS PBO Agri-Tech Automated Farm Network ===");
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
            System.out.print("Kode Sensor: ");
            arr1[i] = scanner.nextLine();
            System.out.print("Pengelola Lahan: ");
            arr2[i] = scanner.nextLine();
            while (true) {
                try {
                    System.out.print("Konsumsi Daya (Watt): ");
                    double val = Double.parseDouble(scanner.nextLine());
                    if (val < 0) throw new AgricultureAlertException("Konsumsi Daya (Watt) tidak boleh negatif!");
                    arr3[i] = val;
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Error: Masukkan angka yang valid!");
                } catch (AgricultureAlertException e) {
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
        AgritechSensor[] listObj = new AgritechSensor[n];
        try {
            for (int i = 0; i < n; i++) {
                listObj[i] = new AgritechSensor(arr1[i], arr2[i], arr3[i]);
            }
        } catch (AgricultureAlertException e) {
            System.out.println("Error Instansiasi: " + e.getMessage());
        }

        System.out.println("Daftar Objek AgritechSensor:");
        for (int i = 0; i < listObj.length; i++) {
            System.out.print((i + 1) + ". ");
            listObj[i].displayInfo();
        }
        System.out.println();

        System.out.println("Part 3: Inheritance & Encapsulation");
        SoilQualitySensor item1 = null;
        HydroponicPumpNode item2 = null;
        try {
            item1 = new SoilQualitySensor(arr1[0], arr2[0], arr3[0], 500.0, "PRO-SPEC");
            if (n > 1) {
                item2 = new HydroponicPumpNode(arr1[1], arr2[1], arr3[1], 120.0, "TYPE-ALPHA");
            } else {
                item2 = new HydroponicPumpNode("DEFAULT-SPEC", "AUTO-OPERATOR", 100.0, 80.0, "TYPE-BETA");
            }
        } catch (AgricultureAlertException e) {
            System.out.println("Error Inheritance: " + e.getMessage());
        }

        System.out.println("Detail SoilQualitySensor:");
        System.out.println("ID: " + item1.getAttr1() + "; Tingkat Kelembaban (%)=" + item1.getChildAttr1() + "; Nilai pH Tanah=" + item1.getChildAttr2());

        System.out.println("Detail HydroponicPumpNode:");
        System.out.println("ID: " + item2.getAttr1() + "; Laju Aliran (L/menit)=" + item2.getChildAttr1() + "; Jenis Nutrisi=" + item2.getChildAttr2());
        System.out.println();

        System.out.println("Part 4: Polymorphism Demo");
        FarmNode[] polyList = new FarmNode[2];
        polyList[0] = item1;
        polyList[1] = item2;

        System.out.println("Item 1: " + polyList[0].getClass().getSimpleName());
        System.out.println("Item 2: " + polyList[1].getClass().getSimpleName());

        for (FarmNode item : polyList) {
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
                if (testVal < 0) throw new AgricultureAlertException("Konsumsi Daya (Watt) tidak boleh negatif!");
                System.out.println("Data valid.");

                System.out.print("Input uji atribut spesifik (coba <= 0): ");
                double testAttr = Double.parseDouble(scanner.nextLine());
                if (testAttr <= 0) throw new AgricultureAlertException("Nilai spesifik harus lebih dari 0!");
                System.out.println("Data valid.");

                ok = true;
                System.out.println("Semua pengujian sistem berhasil dilewati tanpa error kritis.");
            } catch (NumberFormatException e) {
                System.out.println("Error: Format angka tidak valid!");
            } catch (AgricultureAlertException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("\n=== End of Program ===");
        scanner.close();
    }
}
