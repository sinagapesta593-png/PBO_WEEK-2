/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bagianB.PengendalianPerangkatSmartHome;

/**
 *
 * @author ADVAN
 */
public class SmartAC implements Switchable, Connectable {
    private int temperature;
    private boolean isOn;

    public SmartAC(int temperature) {
        this.temperature = temperature;
        this.isOn = false; // Status awal mati
    }

    @Override
    public void turnOn() {
        this.isOn = true;
        System.out.println("[AC Pintar] Dinyalakan pada suhu " + temperature + " C");
    }

    @Override
    public void turnOff() {
        this.isOn = false;
        System.out.println("[AC Pintar] Dimatikan.");
    }

    @Override
    public void connectToWifi(String ssid, String ipAddress) {
        if (!isOn) {
            System.out.println("[Error] AC Pintar harus dinyalakan terlebih dahulu sebelum terhubung ke WiFi!");
        } else {
            System.out.println("[WiFi Device] Terhubung ke jaringan: " + ssid + " (IP: " + ipAddress + ")");
        }
    }
}
