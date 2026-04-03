package edu.smartdevice;

public class Main {
    public static void main(String[] args) {
        SmartWatch watch = new SmartWatch();

        watch.chargeBattery(45);
        watch.connectWifi("Kampus_Hotspot");

        System.out.println("Status Baterai: " + watch.getBatteryLevel() + "%");
        System.out.println("Status Koneksi: " + (watch.isConnected() ? "Connected" : "Disconnected"));
    }
}