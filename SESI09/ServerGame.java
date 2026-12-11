package PROYEKINDIVIDU.SESI09;

// Sesi 9: Inheritance Details (Superclass, Overriding, super method)
public class ServerGame {

    private static int jumlahTransaksi = 0;

    private String namaklien;
    protected String jenisServer = "";
    protected int ramGB;
    protected int storageNvmeGB;
    protected int lamasewa;
    protected double hargaperbulan = 0.0;
    protected double totalharga = 0.0;

    public ServerGame() {
    }

    public ServerGame(String jenisServer, int ramGB, int storageNvmeGB, double hargaperbulan) {
        this.jenisServer = jenisServer;
        this.ramGB = ramGB;
        this.storageNvmeGB = storageNvmeGB;
        this.hargaperbulan = hargaperbulan;
    }

    public void setnamaKlien(String nama) {
        this.namaklien = nama;
    }

    public void setlamasewa(int lama) {
        this.lamasewa = lama;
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

    public void nyalakanServer() {
        IO.println("Status Server    : Menyalakan sistem dasar " + jenisServer + "...");
    }

    public void tampilkanSpesifikasi() {
        IO.println("Spesifikasi Umum : RAM " + ramGB + "GB | NVMe " + storageNvmeGB + "GB");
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
