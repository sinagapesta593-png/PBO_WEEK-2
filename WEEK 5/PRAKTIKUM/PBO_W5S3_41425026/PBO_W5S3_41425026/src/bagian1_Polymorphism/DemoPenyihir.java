/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bagian1_Polymorphism;

/**
 *
 * @author ASUS TUF GAMING
 */
import java.util.*;

class Penyihir {

    public void ucapkanMantra() {
        System.out.println("Mengucapkan mantra dengan cara biasa.");
    }
}

class HarryPotter extends Penyihir {

    @Override
    public void ucapkanMantra() {
        System.out.println("Harry Potter mengucapkan mantra dengan tongkatnya yang unik.");
    }
}

class Hermonie extends Penyihir {

    @Override
    public void ucapkanMantra() {
        System.out.println("Hermione mengucapkan mantra dengan tepat dan percaya diri.");
    }
}

// Class RonWeasley yang mewarisi class Penyihir
class RonWeasley extends Penyihir {

    @Override
    public void ucapkanMantra() {
        System.out.println("Ron Weasley mengucapkan mantra dengan caranya sendiri.");
    }
}

public class DemoPenyihir {

    public static void main(String[] args) {

        Penyihir penyihir1 = new HarryPotter();
        Penyihir penyihir2 = new Hermonie();
        Penyihir penyihir3 = new RonWeasley();

        penyihir1.ucapkanMantra();
        penyihir2.ucapkanMantra();
        penyihir3.ucapkanMantra();
    }
}

