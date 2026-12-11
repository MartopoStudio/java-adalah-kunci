// Sesi 5 & 6: Encapsulation (private & protected)
// Sesi 7: Memory Management (Static Variable, Static Method, & Call Stack)
// Sesi 8 & 9: Hierarchical Inheritance (Superclass)
// Sesi 10: Polymorphism (Method dasar yang akan di-override oleh tiap Subclass)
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

    // Setter & Getter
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

    public double gethargaperbulan() {
        return this.hargaperbulan;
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

    // Sesi 10: Method-method polimorfik yang akan memiliki banyak bentuk di Subclass
    public void nyalakanServer() {
        IO.println("Status Server    : Menyalakan sistem dasar " + jenisServer + "...");
    }

    public void tampilkanSpesifikasi() {
        IO.println("Spesifikasi Umum : RAM " + ramGB + "GB | NVMe " + storageNvmeGB + "GB");
    }

    public String getFasilitasTambahan() {
        return "DDoS Protection Standar";
    }

    // Sesi 7: Call Frame - Simple Variables
    public static double hitungHargaKotor(int lama, double harga) {
        IO.println("[Call Stack] Starting hitungHargaKotor (Simple Variables Frame)");
        double temp = lama * harga;
        IO.println("[Call Stack] Leaving hitungHargaKotor");
        return temp;
    }

    // Perhitungan total biaya + diskon 50% (diwariskan ke semua Subclass)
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