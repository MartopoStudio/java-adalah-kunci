// Sesi 5 & 6: Encapsulation (pembungkusan atribut private & protected)
// Sesi 7: Memory Management (Static Variable, Static Method, & Call Stack)
// Sesi 8 & 9: Hierarchical Inheritance (Superclass / Kelas Induk untuk semua paket server)
public class ServerGame {

    // Sesi 7: Static Variable (menghitung total transaksi bersama untuk semua objek)
    private static int jumlahTransaksi = 0;

    // Sesi 5: Atribut private (hanya diakses melalui Getter & Setter)
    private String namaklien;

    // Sesi 8 & 9: Atribut protected (diwariskan dan bisa diakses langsung oleh kelas anak)
    protected String jenisServer = "";
    protected int ramGB;
    protected int storageNvmeGB;
    protected int lamasewa;
    protected double hargaperbulan = 0.0;
    protected double totalharga = 0.0;

    // Constructor default
    public ServerGame() {
    }

    // Constructor berparameter yang dipanggil oleh kelas anak memakai kata kunci super(...)
    public ServerGame(String jenisServer, int ramGB, int storageNvmeGB, double hargaperbulan) {
        this.jenisServer = jenisServer;
        this.ramGB = ramGB;
        this.storageNvmeGB = storageNvmeGB;
        this.hargaperbulan = hargaperbulan;
    }

    // Sesi 5: Method Setter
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

    // Sesi 5: Method Getter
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

    // Sesi 7: Static Method
    public static int getJumlahTransaksi() {
        return jumlahTransaksi;
    }

    // Sesi 8 & 9: Method induk yang akan diwariskan dan disesuaikan (override) oleh tiap anak
    public void nyalakanServer() {
        IO.println("Status Server    : Menyalakan sistem dasar " + jenisServer + "...");
    }

    public void tampilkanSpesifikasi() {
        IO.println("Spesifikasi Umum : RAM " + ramGB + "GB | NVMe " + storageNvmeGB + "GB");
    }

    // Sesi 7: Call Frame - Simple Variables
    public static double hitungHargaKotor(int lama, double harga) {
        IO.println("[Call Stack] Starting hitungHargaKotor (Simple Variables Frame)");
        double temp = lama * harga;
        IO.println("[Call Stack] Leaving hitungHargaKotor");
        return temp;
    }

    // Sesi 2, 3, & 7: Method perhitungan total biaya yang otomatis diwariskan ke semua kelas anak
    public void hitungtotal() {
        IO.println("[Call Stack] Starting hitungtotal");
        double hargaKotor = hitungHargaKotor(this.lamasewa, this.hargaperbulan);

        // Sesi 3: Control Statement (If-Else) diskon 50% jika sewa minimal 3 bulan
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