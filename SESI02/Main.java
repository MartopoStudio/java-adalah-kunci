package PROYEKINDIVIDU.SESI02;

// Sesi 2: Tipe Data, Variabel, Method, dan Ekspresi
public class Main {

    static double hitungTotal(int lamasewa, double hargaperbulan) {
        double total = lamasewa * hargaperbulan;
        return Math.round(total);
    }

    static void tampilkanRingkasan(String namaklien, String jenisServer, int lamasewa, double totalharga) {
        IO.println("=========================================");
        IO.println("RINGKASAN PENYEWAAN SERVER");
        IO.println("Nama Penyewa : " + namaklien);
        IO.println("Paket Server : " + jenisServer);
        IO.println("Durasi Sewa  : " + lamasewa + " Bulan");
        IO.println("Total Biaya  : Rp " + totalharga);
        IO.println("=========================================");
    }

    public static void main(String[] args) {
        String namaklien = "Melvin";
        String jenisServer = "Minecraft RAM 10GB";
        int lamasewa = 2;
        double hargaperbulan = 250000.0;

        double totalharga = hitungTotal(lamasewa, hargaperbulan);

        tampilkanRingkasan(namaklien, jenisServer, lamasewa, totalharga);
    }
}
