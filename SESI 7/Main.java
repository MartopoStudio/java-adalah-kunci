// Sesi 2: Tipe data, Variable, Method, Ekspresi
// Sesi 3: Control Statement
// Sesi 4: Function & Parameter
// Sesi 5 & 6: Encapsulation (concept)
// Sesi 7: Memory Management (Typical Calling Sequence, Simple & Reference Variables, Static)
public class Main {

    // Sesi 7 (4c): Call Frames - Reference Variables
    // Parameter 'data' (ServerGame) dan 'status' (String) adalah reference variables
    // yang menyimpan alamat referensi menuju objek asli di Heap Memory
    void cetakStruk(ServerGame data, String status) {
        IO.println("[Call Stack] Starting cetakStruk (Reference Variables Frame)");
        IO.println("\n=========================================");
        IO.println("STRUK PENYEWAAN SERVER");
        IO.println("Status Transaksi : " + status.toString()); // mengakses objek String via referensi
        IO.println("Nama Penyewa     : " + data.getnamaKlien()); // mengakses objek ServerGame via referensi
        IO.println("Paket Server     : " + data.getjenisServer());
        IO.println("Durasi Sewa      : " + data.getlamasewa() + " Bulan");

        // Sesi 3: Control Statement (If) untuk informasi diskon
        if (data.getlamasewa() >= 3) {
            IO.println("Keterangan       : Selamat kamu mendapatkan diskon 50%!");
        }

        IO.println("Total Biaya      : Rp " + data.gettotalharga());
        // Sesi 7: Memanggil static method langsung melalui nama class ServerGame
        IO.println("Total Transaksi  : " + ServerGame.getJumlahTransaksi());
        IO.println("Terimakasih sudah menggunakan layanan kami!");
        IO.println("=========================================");
        IO.println("[Call Stack] Leaving cetakStruk");
    }

    // Sesi 7 (4a): A Typical Calling Sequence (titik awal alur eksekusi Call Stack)
    void main() {
        IO.println("[Call Stack] Starting main");

        // Membuat objek InputSewa di Heap Memory
        InputSewa prosesInput = new InputSewa();

        IO.println("[Call Stack] main calling jalankanInput");
        // Variabel referensi 'hasilData' menerima referensi objek ServerGame dari jalankanInput()
        ServerGame hasilData = prosesInput.jalankanInput();

        // Sesi 7 (4c): Membuat reference variable String secara eksplisit di Heap Memory
        String statusTransaksi = new String("BERHASIL");

        IO.println("[Call Stack] main calling cetakStruk");
        // Mengirimkan reference variables (hasilData dan statusTransaksi) ke call frame cetakStruk
        cetakStruk(hasilData, statusTransaksi);

        IO.println("[Call Stack] Leaving main");
    }
}
