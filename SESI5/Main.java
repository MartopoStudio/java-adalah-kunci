import java.util.Scanner;

// Sesi 5: Encapsulation (Concept)
// Mengakses dan mengubah data objek ServerGame melalui Setter dan Getter
public class Main {

    void main() {
        Scanner input = new Scanner(System.in);
        ServerGame dataSewa = new ServerGame();

        IO.print("Masukkan nama klien: ");
        dataSewa.setnamaKlien(input.nextLine());

        IO.println("\nPILIHAN SERVER GAME");
        IO.println("1. Minecraft - RAM 10GB NVME 3GB - 250.000");
        IO.println("2. CS2 - RAM 8GB NVME 3GB - 550.000");
        IO.println("3. SAMP - RAM 4GB NVME 1GB - 150.000");
        IO.print("Masukkan pilihanmu: ");
        int pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                dataSewa.setjenisServer("Minecraft RAM 10GB");
                dataSewa.sethargaperbulan(250000);
                break;
            case 2:
                dataSewa.setjenisServer("CS2 RAM 8GB");
                dataSewa.sethargaperbulan(550000);
                break;
            case 3:
                dataSewa.setjenisServer("SAMP RAM 4GB");
                dataSewa.sethargaperbulan(150000);
                break;
            default:
                IO.print("Maaf pilihanmu tidak valid");
                System.exit(0);
        }

        IO.print("Masukkan Lama Sewa per Bulan: ");
        int lama = input.nextInt();

        if (lama <= 0) {
            IO.print("Minimal sewa adalah 1 bulan!");
            System.exit(0);
        } else {
            dataSewa.setlamasewa(lama);
        }

        dataSewa.hitungtotal();

        IO.println("\nSTRUK PENYEWAAN SERVER");
        IO.println("Nama Penyewa: " + dataSewa.getnamaKlien());
        IO.println("Paket Server: " + dataSewa.getjenisServer());
        IO.println("Durasi Sewa: " + dataSewa.getlamasewa() + " Bulan");
        if (dataSewa.getlamasewa() >= 3) {
            IO.println("Selamat kamu mendapatkan diskon");
        }
        IO.println("Total Biaya: " + dataSewa.gettotalharga());
        IO.println("Terimakasih sudah menggunakan layanan kami!");

        input.close();
    }
}
