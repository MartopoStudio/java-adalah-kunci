package PROYEKINDIVIDU.SESI07;

import java.util.Scanner;

// Sesi 7: Memory Management
public class InputSewa {

    public ServerGame jalankanInput() {
        IO.println("[Call Stack] Starting jalankanInput");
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

        IO.println("[Call Stack] jalankanInput calling hitungtotal");
        dataSewa.hitungtotal();

        input.close();
        IO.println("[Call Stack] Leaving jalankanInput");
        return dataSewa;
    }
}
