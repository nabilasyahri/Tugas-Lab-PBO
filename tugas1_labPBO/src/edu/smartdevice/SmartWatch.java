package edu.smartdevice;

public class SmartWatch implements Rechargeable, Connectable {
    private int batteryLevel;
    private boolean connected;
    private String ssid;

    public SmartWatch() {
        this.batteryLevel = 0; // Default awal
        this.connected = false;
        this.ssid = "";
    }

    @Override
    public void chargeBattery(int menit) {
        batteryLevel += menit; // 1 menit = 1%
        if (batteryLevel > 100) {
            batteryLevel = 100; // Maksimal 100%
        }
        System.out.println("Charging... Battery now at " + batteryLevel + "%");
    }

    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public void connectWifi(String ssid) {
        if (ssid != null && !ssid.trim().isEmpty()) {
            this.ssid = ssid;
            this.connected = true;
            System.out.println("Berhasil terhubung ke WiFi: " + ssid);
        } else {
            System.out.println("SSID tidak valid!");
        }
    }

    @Override
    public boolean isConnected() {
        return connected;
    }
}