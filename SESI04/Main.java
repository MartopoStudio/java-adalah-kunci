package PROYEKINDIVIDU.SESI04;

import java.util.Scanner;

// Sesi 4: Function & Parameter
public class Main {

    static double hitungHargaKotor(int lama, double harga) {
        return lama * harga;
    }

    static double hitungTotalBiaya(double hargaKotor, int lama) {
        if (lama >= 3) {
            double diskon = hargaKotor * 0.5;
            return hargaKotor - diskon;
        } else {
            return hargaKotor;
        }
    }

    static void cetakStruk(String nama, String paket, int lama, double total) {
        IO.println("\nSTRUK PENYEWAAN SERVER");
        IO.println("Nama Penyewa : " + nama);
        IO.println("Paket Server : " + paket);
        IO.println("Durasi Sewa  : " + lama + " Bulan");
        if (lama >= 3) {
            IO.println("Selamat kamu mendapatkan diskon");
        }
        IO.println("Total Biaya  : " + total);
        IO.println("Terimakasih sudah menggunakan layanan kami!");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        IO.print("Masukkan nama klien: ");
        String namaklien = input.nextLine();

        IO.println("\nPILIHAN SERVER GAME");
        IO.println("1. Minecraft - RAM 10GB NVME 3GB - 250.000");
        IO.println("2. CS2 - RAM 8GB NVME 3GB - 550.000");
        IO.println("3. SAMP - RAM 4GB NVME 1GB - 150.000");
        IO.print("Masukkan pilihanmu: ");
        int pilihan = input.nextInt();

        String jenisServer = "";
        double hargaperbulan = 0.0;

        switch (pilihan) {
            case 1:
                jenisServer = "Minecraft RAM 10GB";
                hargaperbulan = 250000;
                break;
            case 2:
                jenisServer = "CS2 RAM 8GB";
                hargaperbulan = 550000;
                break;
            case 3:
                jenisServer = "SAMP RAM 4GB";
                hargaperbulan = 150000;
                break;
            default:
                IO.println("Maaf pilihanmu tidak valid");
                System.exit(0);
        }

        IO.print("Masukkan Lama Sewa per Bulan: ");
        int lamasewa = input.nextInt();

        if (lamasewa <= 0) {
            IO.println("Minimal sewa adalah 1 bulan!");
            System.exit(0);
        }

        double hargaKotor = hitungHargaKotor(lamasewa, hargaperbulan);
        double totalharga = hitungTotalBiaya(hargaKotor, lamasewa);

        cetakStruk(namaklien, jenisServer, lamasewa, totalharga);

        input.close();
    }
}
