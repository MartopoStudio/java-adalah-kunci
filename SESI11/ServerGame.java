package SESI11;

// Sesi 11: Menambahkan validasi Exception Handling (throw & throws) pada Setter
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

    // Sesi 11: Melempar exception jika nama klien kosong
    public void setnamaKlien(String nama) throws IllegalArgumentException {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama klien tidak boleh kosong!");
        }
        this.namaklien = nama;
    }

    public void setjenisServer(String jenis) {
        this.jenisServer = jenis;
    }

    // Sesi 11: Melempar exception jika lama sewa <= 0 (menggantikan System.exit)
    public void setlamasewa(int lama) throws IllegalArgumentException {
        if (lama <= 0) {
            throw new IllegalArgumentException("Minimal durasi sewa adalah 1 bulan!");
        }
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

    public void nyalakanServer() {
        IO.println("Status Server    : Menyalakan sistem dasar " + jenisServer + "...");
    }

    public void tampilkanSpesifikasi() {
        IO.println("Spesifikasi Umum : RAM " + ramGB + "GB | NVMe " + storageNvmeGB + "GB");
    }

    public String getFasilitasTambahan() {
        return "DDoS Protection Standar";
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
