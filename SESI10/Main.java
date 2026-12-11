// Sesi 10: Eksekusi Polymorphism (Dynamic Method Dispatch)
public class Main {

    // Parameter bertipe Superclass (ServerGame) menerima berbagai wujud Subclass
    void cetakStruk(ServerGame data, String status) {
        IO.println("[Call Stack] Starting cetakStruk (Reference Variables Frame)");
        IO.println("\n=========================================");
        IO.println("STRUK PENYEWAAN SERVER");
        IO.println("Status Transaksi : " + status.toString());
        IO.println("Nama Penyewa     : " + data.getnamaKlien());
        IO.println("Paket Server     : " + data.getjenisServer());

        // Sesi 10: Polymorphism - 1 nama method, hasil berbeda sesuai Subclass aktif
        data.nyalakanServer();
        data.tampilkanSpesifikasi();
        IO.println("Bonus Layanan    : " + data.getFasilitasTambahan());

        IO.println("Durasi Sewa      : " + data.getlamasewa() + " Bulan");

        if (data.getlamasewa() >= 3) {
            IO.println("Keterangan       : Selamat kamu mendapatkan diskon 50%!");
        }

        IO.println("Total Biaya      : Rp " + data.gettotalharga());
        IO.println("Total Transaksi  : " + ServerGame.getJumlahTransaksi());

        // Pengecekan silsilah objek secara runtime
        IO.println("--- Cek Keturunan Class (instanceof) ---");
        IO.println("Turunan ServerGame?      : " + (data instanceof ServerGame));
        IO.println("Objek ServerMinecraft?   : " + (data instanceof ServerMinecraft));
        IO.println("Objek ServerCS2?         : " + (data instanceof ServerCS2));
        IO.println("Objek ServerSAMP?        : " + (data instanceof ServerSAMP));

        IO.println("Terimakasih sudah menggunakan layanan kami!");
        IO.println("=========================================");
        IO.println("[Call Stack] Leaving cetakStruk");
    }

    void main() {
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