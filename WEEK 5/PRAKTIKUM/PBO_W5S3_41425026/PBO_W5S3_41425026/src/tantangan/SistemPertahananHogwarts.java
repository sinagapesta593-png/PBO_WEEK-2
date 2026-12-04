/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tantangan;

/**
 *
 * @author ASUS TUF GAMING
 */
import java.util.ArrayList;
import java.util.List;

abstract class MantraPerlindungan {

    // Method untuk mengaktifkan mantra
    public abstract void aktifkan();

    // Method untuk menonaktifkan mantra
    public abstract void nonaktifkan();
}

class Protego extends MantraPerlindungan {

    @Override
    public void aktifkan() {
        System.out.println("Perisai Protego terbentuk!");
    }

    @Override
    public void nonaktifkan() {
        System.out.println("Perisai Protego dinonaktifkan.");
    }
}

class Fidelius extends MantraPerlindungan {

    private String secretKeeper;

    public Fidelius(String secretKeeper) {
        this.secretKeeper = secretKeeper;
    }

    @Override
    public void aktifkan() {
        System.out.println("Fidelius diaktifkan oleh secret keeper: "
                + secretKeeper);
    }

    @Override
    public void nonaktifkan() {
        System.out.println("Fidelius dinonaktifkan.");
    }
}

class MantraAntiApparition extends MantraPerlindungan {

    private String area;

    public MantraAntiApparition(String area) {
        this.area = area;
    }

    @Override
    public void aktifkan() {
        System.out.println("Mantra Anti-Apparition aktif di area: "
                + area);
    }

    @Override
    public void nonaktifkan() {
        System.out.println("Mantra Anti-Apparition dinonaktifkan di area: "
                + area);
    }
}

class SistemPertahanan {

    private List<MantraPerlindungan> daftarMantra;

    public SistemPertahanan() {
        daftarMantra = new ArrayList<>();
    }

    // Method untuk menambahkan mantra
    public void tambahMantra(MantraPerlindungan mantra) {
        daftarMantra.add(mantra);
    }

    // Method untuk mengaktifkan semua mantra
    public void aktifkanSemuaMantra() {

        for (MantraPerlindungan mantra : daftarMantra) {
            mantra.aktifkan();
        }
    }

    // Method untuk menonaktifkan semua mantra
    public void nonaktifkanSemuaMantra() {

        for (MantraPerlindungan mantra : daftarMantra) {
            mantra.nonaktifkan();
        }
    }
}

public class SistemPertahananHogwarts {

    public static void main(String[] args) {

        // Membuat objek sistem pertahanan
        SistemPertahanan sistem = new SistemPertahanan();

        // Membuat beberapa objek mantra perlindungan
        MantraPerlindungan protego = new Protego();

        MantraPerlindungan fidelius =
                new Fidelius("Albus Dumbledore");

        MantraPerlindungan antiApparition =
                new MantraAntiApparition("Hogwarts");

        // Menambahkan mantra ke sistem pertahanan
        sistem.tambahMantra(protego);
        sistem.tambahMantra(fidelius);
        sistem.tambahMantra(antiApparition);

        // Mengaktifkan semua mantra
        sistem.aktifkanSemuaMantra();

        // Menonaktifkan semua mantra
        sistem.nonaktifkanSemuaMantra();
    }
}

