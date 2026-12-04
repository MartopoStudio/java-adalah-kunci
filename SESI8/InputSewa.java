import java.util.Scanner;

// Sesi 3: Control Statement (Switch-Case & If-Else)
// Sesi 4: Function & Parameter
// Sesi 7: Memory Management (Heap & Call Stack)
// Sesi 8 & 9: Instansiasi objek Subclass melalui referensi Superclass
public class InputSewa {

    public ServerGame jalankanInput() {
        IO.println("[Call Stack] Starting jalankanInput");
        Scanner input = new Scanner(System.in);

        // Variabel referensi bertipe induk (ServerGame) yang bisa menampung ketiga kelas anak
        ServerGame dataSewa = null;

        IO.print("Masukkan nama klien: ");
        String nama = input.nextLine();

        IO.println("\nPILIHAN SERVER GAME");
        IO.println("1. Minecraft - RAM 10GB NVME 3GB - 250.000");
        IO.println("2. CS2 - RAM 8GB NVME 3GB - 550.000");
        IO.println("3. SAMP - RAM 4GB NVME 1GB - 150.000");
        IO.print("Masukkan pilihanmu: ");
        int pilihan = input.nextInt();

        // Sesi 3 & Sesi 8-9: Membuat objek kelas anak sesuai pilihan user
        switch (pilihan) {
            case 1:
                dataSewa = new ServerMinecraft();
                break;
            case 2:
                dataSewa = new ServerCS2();
                break;
            case 3:
                dataSewa = new ServerSAMP();
                break;
            default:
                IO.print("Maaf pilihanmu tidak valid");
                System.exit(0);
        }

        // Memanggil method warisan dari kelas induk (ServerGame)
        dataSewa.setnamaKlien(nama);

        IO.print("Masukkan Lama Sewa per Bulan: ");
        int lama = input.nextInt();

        // Sesi 3: Validasi lama sewa minimal 1 bulan
        if (lama <= 0) {
            IO.print("Minimal sewa adalah 1 bulan!");
            System.exit(0);
        } else {
            dataSewa.setlamasewa(lama);
        }

        // Memanggil method hitungtotal() yang diwarisi dari ServerGame
        IO.println("[Call Stack] jalankanInput calling hitungtotal");
        dataSewa.hitungtotal();

        input.close();
        IO.println("[Call Stack] Leaving jalankanInput");
        return dataSewa;
    }
}
