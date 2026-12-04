// Sesi 2: Tipe Data, Variabel, Method, dan Ekspresi
// Konsep: Penggunaan tipe data (String, int, double), operator aritmatika, Math, dan method dasar
public class Main {

    // Method untuk menghitung total harga menggunakan ekspresi aritmatika
    double hitungTotal(int lamasewa, double hargaperbulan) {
        double total = lamasewa * hargaperbulan;
        return Math.round(total);
    }

    // Method untuk menampilkan ringkasan transaksi
    void tampilkanRingkasan(String namaklien, String jenisServer, int lamasewa, double totalharga) {
        IO.println("=========================================");
        IO.println("RINGKASAN PENYEWAAN SERVER");
        IO.println("Nama Penyewa : " + namaklien);
        IO.println("Paket Server : " + jenisServer);
        IO.println("Durasi Sewa  : " + lamasewa + " Bulan");
        IO.println("Total Biaya  : Rp " + totalharga);
        IO.println("=========================================");
    }

    void main() {
        // Deklarasi dan penugasan variabel dengan berbagai tipe data
        String namaklien = "Melvin";
        String jenisServer = "Minecraft RAM 10GB";
        int lamasewa = 2;
        double hargaperbulan = 250000.0;

        // Pemanggilan method dan penyimpanan hasil ekspresi ke variabel
        double totalharga = hitungTotal(lamasewa, hargaperbulan);

        tampilkanRingkasan(namaklien, jenisServer, lamasewa, totalharga);
    }
}
