package edu.transport;

public class Main {
    public static void main(String[] args) {
        Kendaraan mobil = new Mobil("Avanza", 150);
        Kendaraan motor = new Motor("Vario", 100);

        double jarak = 120;

        System.out.println("Waktu tempuh " + mobil.getNama() + " : " + mobil.hitungWaktuTempuh(jarak) + " jam");
        System.out.println("Waktu tempuh " + motor.getNama() + " : " + motor.hitungWaktuTempuh(jarak) + " jam");
    }
}