package W04S02S03_Packages_Encapsulation_Interfaces;

/**
 * Modul 6 - Kasus 4: Sistem Smart Home (Multiple Interface Implementation)
 * Implementasi interface ISwitchable dan IConnectable.
 */
public class PerangkatSmartHome {

    interface ISwitchable {
        void meNyala();
        void mati();
    }

    interface IConnectable {
        void hubungkanWiFi(String ssid);
    }

    static class LampuPintar implements ISwitchable, IConnectable {
        @Override
        public void meNyala() {
            System.out.println("Lampu Pintar: ON (Menyala redup)");
        }

        @Override
        public void mati() {
            System.out.println("Lampu Pintar: OFF");
        }

        @Override
        public void hubungkanWiFi(String ssid) {
            System.out.println("Terhubung ke jaringan Wi-Fi: " + ssid);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 4: PERANGKAT SMART HOME ===");
        LampuPintar lamp = new LampuPintar();
        lamp.hubungkanWiFi("Home_Network_5G");
        lamp.meNyala();
        lamp.mati();
    }
}
