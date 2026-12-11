package SESI11;

import java.util.InputMismatchException;

// Sesi 11: Menangani seluruh kemungkinan Exception secara terpusat di Main
public class Main {

    void cetakStruk(ServerGame data, String status) {
        IO.println("[Call Stack] Starting cetakStruk (Reference Variables Frame)");
        IO.println("\n=========================================");
        IO.println("STRUK PENYEWAAN SERVER");
        IO.println("Status Transaksi : " + status.toString());
        IO.println("Nama Penyewa     : " + data.getnamaKlien());
        IO.println("Paket Server     : " + data.getjenisServer());

        data.nyalakanServer();
        data.tampilkanSpesifikasi();
        IO.println("Bonus Layanan    : " + data.getFasilitasTambahan());

        IO.println("Durasi Sewa      : " + data.getlamasewa() + " Bulan");

        if (data.getlamasewa() >= 3) {
            IO.println("Keterangan       : Selamat kamu mendapatkan diskon 50%!");
        }

        IO.println("Total Biaya      : Rp " + data.gettotalharga());
        IO.println("Total Transaksi  : " + ServerGame.getJumlahTransaksi());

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

        try {
            IO.println("[Call Stack] main calling jalankanInput");
            ServerGame hasilData = prosesInput.jalankanInput();

            String statusTransaksi = new String("BERHASIL");

            IO.println("[Call Stack] main calling cetakStruk");
            cetakStruk(hasilData, statusTransaksi);

        } catch (InputMismatchException e) {
            IO.println("\n[ERROR TIPE INPUT] " + e.getMessage());
        } catch (IllegalArgumentException e) {
            IO.println("\n[ERROR VALIDASI DATA] " + e.getMessage());
        } catch (Exception e) {
            IO.println("\n[ERROR SISTEM] Terjadi kesalahan tak terduga: " + e.getMessage());
        } finally {
            IO.println("[Finally] Proses transaksi selesai dijalankan.");
            IO.println("[Call Stack] Leaving main");
        }
    }
}
