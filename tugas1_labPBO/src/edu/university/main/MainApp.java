package edu.university.main;

import edu.university.model.Mahasiswa;
import edu.university.staff.*;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("=== DATA MAHASISWA ===");
        Mahasiswa[] daftarMahasiswa = {
                new Mahasiswa("101", "Budi", 3.8),
                new Mahasiswa("102", "Siti", 3.2),
                new Mahasiswa("103", "Andi", 2.4)
        };

        for (Mahasiswa mhs : daftarMahasiswa) {
            System.out.println("NIM: " + mhs.getNim() +
                    ", Nama: " + mhs.getNama() +
                    ", IPK: " + mhs.getIpk() +
                    " (" + mhs.getKategoriIPK() + ")");
        }

        System.out.println("\n=== DATA PEGAWAI ===");
        Pegawai[] daftarPegawai = {
                new Dosen("Pak Joko", 4000000, 10),
                new StafAdministrasi("Mbak Rina", 3000000, 5)
        };

        for (Pegawai p : daftarPegawai) {
            // Polimorfisme terjadi di sini saat pemanggilan hitungGaji()
            System.out.println("Nama: " + p.getNama() + ", Total Gaji: Rp" + p.hitungGaji());
        }
    }
}