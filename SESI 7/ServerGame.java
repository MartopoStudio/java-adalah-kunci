// Sesi 5 & 6: Encapsulation (pembungkusan atribut private dengan getter & setter)
// Sesi 7: Memory Management (Static Variable, Static Method, & Call Frame Simple Variables)
public class ServerGame {

    // Sesi 7: Static Variable (disimpan di memori kelas/static, dipakai bersama oleh semua objek)
    private static int jumlahTransaksi = 0;

    // Sesi 5: Atribut private (data dikunci agar tidak diubah sembarangan dari luar class)
    private String namaklien;
    private String jenisServer = "";
    private int lamasewa;
    private double hargaperbulan = 0.0;
    private double totalharga = 0.0;

    // Sesi 5: Setter methods untuk mengisi/mengubah nilai atribut private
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

    // Sesi 5: Getter methods untuk membaca nilai atribut private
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

    // Sesi 7: Static Method (dapat dipanggil langsung lewat nama class ServerGame tanpa membuat objek)
    public static int getJumlahTransaksi() {
        return jumlahTransaksi;
    }

    // Sesi 7 (4b): Call Frames - Simple Variables
    // Parameter primitif (lama, harga) dan variabel lokal (temp) dialokasikan di Stack Frame khusus method ini
    public static double hitungHargaKotor(int lama, double harga) {
        IO.println("[Call Stack] Starting hitungHargaKotor (Simple Variables Frame)");
        double temp; // variabel lokal sederhana di dalam call frame
        temp = lama * harga;
        IO.println("[Call Stack] Leaving hitungHargaKotor");
        return temp; // mengembalikan nilai hasil perhitungan lalu menghapus frame dari stack
    }

    // Sesi 2, 3, & 7: Method perhitungan total biaya + pelacakan Call Stack
    public void hitungtotal() {
        IO.println("[Call Stack] Starting hitungtotal");

        // Memanggil method static dengan simple variables (int & double)
        double hargaKotor = hitungHargaKotor(this.lamasewa, this.hargaperbulan);

        // Sesi 3: Control Statement (If-Else) untuk menentukan diskon
        if (lamasewa >= 3) {
            double diskon = hargaKotor * 0.5;
            this.totalharga = hargaKotor - diskon; // Diskon 50% jika sewa >= 3 bulan
        } else {
            this.totalharga = hargaKotor;
        }

        // Menambah penghitung static variable setiap kali transaksi selesai dihitung
        jumlahTransaksi++;

        IO.println("[Call Stack] Leaving hitungtotal");
    }
}
