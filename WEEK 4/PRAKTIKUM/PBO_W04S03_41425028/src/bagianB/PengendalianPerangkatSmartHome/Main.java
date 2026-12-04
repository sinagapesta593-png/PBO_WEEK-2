/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bagianB.PengendalianPerangkatSmartHome;

/**
 *
 * @author ADVAN
 */
public class Main {
    public static void main(String[] args) {
        // Simulasi Lampu Pintar
        SmartLamp lampu = new SmartLamp(80);
        lampu.turnOn();
        lampu.connectToWifi("Rumah_Indah_5G", "192.168.1.50");

        // Simulasi AC Pintar
        SmartAC ac = new SmartAC(22);
        ac.turnOn();
        ac.connectToWifi("Rumah_Indah_5G", "192.168.1.51");
        ac.turnOff();
    }
}