package PROYEKINDIVIDU.SESI08;

// Sesi 8: Inheritance Basic
public class Main {

    static void cetakStruk(ServerGame data, String status) {
        IO.println("\n=========================================");
        IO.println("STRUK PENYEWAAN SERVER (SESI 8)");
        IO.println("Status Transaksi : " + status);
        IO.println("Nama Penyewa     : " + data.getnamaKlien());
        IO.println("Paket Server     : " + data.getjenisServer());
        data.tampilkanSpesifikasiUmum();
        IO.println("Durasi Sewa      : " + data.getlamasewa() + " Bulan");

        if (data.getlamasewa() >= 3) {
            IO.println("Keterangan       : Selamat kamu mendapatkan diskon 50%!");
        }

        IO.println("Total Biaya      : Rp " + data.gettotalharga());
        IO.println("Total Transaksi  : " + ServerGame.getJumlahTransaksi());
        IO.println("Terimakasih sudah menggunakan layanan kami!");
        IO.println("=========================================");
    }

    public static void main(String[] args) {
        InputSewa prosesInput = new InputSewa();
        ServerGame hasilData = prosesInput.jalankanInput();
        cetakStruk(hasilData, "BERHASIL");
    }
}
