package PROYEKINDIVIDU.SESI06;

// Sesi 6: Implementation Encapsulation in Case Study
public class Main {

    static void cetakStruk(ServerGame data) {
        IO.println("STRUK PENYEWAAN SERVER");
        IO.println("Nama Penyewa: " + data.getnamaKlien());
        IO.println("Paket Server: " + data.getjenisServer());
        IO.println("Durasi Sewa: " + data.getlamasewa() + " Bulan");

        if (data.getlamasewa() >= 3) {
            IO.println("Selamat kamu mendapatkan diskon");
        }
        IO.println("Total Biaya: " + data.gettotalharga());
        IO.println("Terimakasih sudah menggunakan layanan kami!");
    }

    public static void main(String[] args) {
        InputSewa prosesInput = new InputSewa();
        ServerGame hasilData = prosesInput.jalankanInput();
        cetakStruk(hasilData);
    }
}
