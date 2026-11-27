import java.util.Scanner;

// Sesi 2: Tipe Data, Variabel, Method, Ekspresi
// Sesi 3: Control Statement (Switch-Case & If-Else)
public class Main {

    void main() {
        Scanner input = new Scanner(System.in);

        String namaklien;
        String jenisServer = "";
        int lamasewa;
        double hargaperbulan = 0.0;
        double totalharga = 0.0;

        IO.print("Masukkan nama klien: ");
        namaklien = input.nextLine();

        IO.println("\nPILIHAN SERVER GAME");
        IO.println("1. Minecraft - RAM 10GB NVME 3GB - 250.000");
        IO.println("2. CS2 - RAM 8GB NVME 3GB - 550.000");
        IO.println("3. SAMP - RAM 4GB NVME 1GB - 150.000");
        IO.print("Masukkan pilihanmu: ");
        int pilihan = input.nextInt();

        // Control Statement: Switch-Case untuk pemilihan paket server
        switch (pilihan) {
            case 1:
                jenisServer = "Minecraft RAM 10GB";
                hargaperbulan = 250000;
                break;
            case 2:
                jenisServer = "CS2 RAM 8GB";
                hargaperbulan = 550000;
                break;
            case 3:
                jenisServer = "SAMP RAM 4GB";
                hargaperbulan = 150000;
                break;
            default:
                IO.println("Maaf pilihanmu tidak valid");
                System.exit(0);
        }

        IO.print("Masukkan Lama Sewa per Bulan: ");
        lamasewa = input.nextInt();

        // Control Statement: If-Else untuk validasi lama sewa minimal 1 bulan
        if (lamasewa <= 0) {
            IO.println("Minimal sewa adalah 1 bulan!");
            System.exit(0);
        }

        double hargaKotor = lamasewa * hargaperbulan;

        // Control Statement: If-Else untuk perhitungan diskon 50% jika sewa >= 3 bulan
        if (lamasewa >= 3) {
            double diskon = hargaKotor * 0.5;
            totalharga = hargaKotor - diskon;
        } else {
            totalharga = hargaKotor;
        }

        IO.println("\nSTRUK PENYEWAAN SERVER");
        IO.println("Nama Penyewa : " + namaklien);
        IO.println("Paket Server : " + jenisServer);
        IO.println("Durasi Sewa  : " + lamasewa + " Bulan");
        if (lamasewa >= 3) {
            IO.println("Selamat kamu mendapatkan diskon");
        }
        IO.println("Total Biaya  : " + totalharga);
        IO.println("Terimakasih sudah menggunakan layanan kami!");

        input.close();
    }
}
