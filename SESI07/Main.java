package PROYEKINDIVIDU.SESI07;

// Sesi 7: Memory Management
public class Main {

    static void cetakStruk(ServerGame data, String status) {
        IO.println("[Call Stack] Starting cetakStruk (Reference Variables Frame)");
        IO.println("\n=========================================");
        IO.println("STRUK PENYEWAAN SERVER");
        IO.println("Status Transaksi : " + status.toString());
        IO.println("Nama Penyewa     : " + data.getnamaKlien());
        IO.println("Paket Server     : " + data.getjenisServer());
        IO.println("Durasi Sewa      : " + data.getlamasewa() + " Bulan");

        if (data.getlamasewa() >= 3) {
            IO.println("Keterangan       : Selamat kamu mendapatkan diskon 50%!");
        }

        IO.println("Total Biaya      : Rp " + data.gettotalharga());
        IO.println("Total Transaksi  : " + ServerGame.getJumlahTransaksi());
        IO.println("Terimakasih sudah menggunakan layanan kami!");
        IO.println("=========================================");
        IO.println("[Call Stack] Leaving cetakStruk");
    }

    public static void main(String[] args) {
        IO.println("[Call Stack] Starting main");

        InputSewa prosesInput = new InputSewa();

        IO.println("[Call Stack] main calling jalankanInput");
        ServerGame hasilData = prosesInput.jalankanInput();

        String statusTransaksi = new String("BERHASIL");

        IO.println("[Call Stack] main calling cetakStruk");
        cetakStruk(hasilData, statusTransaksi);

        IO.println("[Call Stack] Leaving main");
    }
}
