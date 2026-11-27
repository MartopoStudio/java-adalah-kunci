// Sesi 5: Encapsulation (Concept)
// Membungkus atribut dengan access modifier private serta menyediakan Getter & Setter
public class ServerGame {

    private String namaklien;
    private String jenisServer = "";
    private int lamasewa;
    private double hargaperbulan = 0.0;
    private double totalharga = 0.0;

    // Setter Methods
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

    // Getter Methods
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

    // Method perhitungan total biaya
    public void hitungtotal() {
        double hargaKotor = this.lamasewa * this.hargaperbulan;

        if (lamasewa >= 3) {
            double diskon = hargaKotor * 0.5;
            this.totalharga = hargaKotor - diskon;
        } else {
            this.totalharga = hargaKotor;
        }
    }
}
