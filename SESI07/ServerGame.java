package PROYEKINDIVIDU.SESI07;

// Sesi 7: Memory Management
public class ServerGame {

    private static int jumlahTransaksi = 0;

    private String namaklien;
    private String jenisServer = "";
    private int lamasewa;
    private double hargaperbulan = 0.0;
    private double totalharga = 0.0;

    public void setnamaKlien(String nama) {
        this.namaklien = nama;
    }

    public void setjenisServer(String jenis) {
        this.jenisServer = jenis;
    }

    public void setlamasewa(int lama) {
        this.lamasewa = lama;
    }

    public void sethargaperbulan(double harga) {
        this.hargaperbulan = harga;
    }

    public String getnamaKlien() {
        return this.namaklien;
    }

    public String getjenisServer() {
        return this.jenisServer;
    }

    public int getlamasewa() {
        return this.lamasewa;
    }

    public double gettotalharga() {
        return this.totalharga;
    }

    public static int getJumlahTransaksi() {
        return jumlahTransaksi;
    }

    public static double hitungHargaKotor(int lama, double harga) {
        IO.println("[Call Stack] Starting hitungHargaKotor (Simple Variables Frame)");
        double temp = lama * harga;
        IO.println("[Call Stack] Leaving hitungHargaKotor");
        return temp;
    }

    public void hitungtotal() {
        IO.println("[Call Stack] Starting hitungtotal");
        double hargaKotor = hitungHargaKotor(this.lamasewa, this.hargaperbulan);

        if (lamasewa >= 3) {
            double diskon = hargaKotor * 0.5;
            this.totalharga = hargaKotor - diskon;
        } else {
            this.totalharga = hargaKotor;
        }

        jumlahTransaksi++;
        IO.println("[Call Stack] Leaving hitungtotal");
    }
}
