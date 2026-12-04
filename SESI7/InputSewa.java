import java.util.Scanner;

// Sesi 3: Control Statement (Switch-Case & If-Else)
// Sesi 4: Function & Parameter (mengembalikan objek ServerGame)
// Sesi 7: Memory Management (Alokasi objek di Heap & Typical Calling Sequence)
public class InputSewa {

    public ServerGame jalankanInput() {
        // Sesi 7 (4a): A Typical Calling Sequence (menampilkan urutan masuk ke method di Call Stack)
        IO.println("[Call Stack] Starting jalankanInput");

        Scanner input = new Scanner(System.in);

        // Sesi 7: Instansiasi objek baru di Heap Memory, referensinya disimpan di variabel 'dataSewa' (Stack)
        ServerGame dataSewa = new ServerGame();

        IO.print("Masukkan nama klien: ");
        dataSewa.setnamaKlien(input.nextLine());

        IO.println("\nPILIHAN SERVER GAME");
        IO.println("1. Minecraft - RAM 10GB NVME 3GB - 250.000");
        IO.println("2. CS2 - RAM 8GB NVME 3GB - 550.000");
        IO.println("3. SAMP - RAM 4GB NVME 1GB - 150.000");
        IO.print("Masukkan pilihanmu: ");
        int pilihan = input.nextInt();

        // Sesi 3: Control Statement (Switch-Case) untuk memilih paket server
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
                IO.print("Maaf pilihanmu tidak valid"); // Logic Fallback
                System.exit(0);
        }

        IO.print("Masukkan Lama Sewa per Bulan: ");
        int lama = input.nextInt();

        // Sesi 3: Control Statement (If-Else) untuk validasi lama sewa minimal 1 bulan
        if (lama <= 0) {
            IO.print("Minimal sewa adalah 1 bulan!");
            System.exit(0);
        } else {
            dataSewa.setlamasewa(lama);
        }

        // Sesi 7 (4a): Melanjutkan urutan pemanggilan method (jalankanInput memanggil hitungtotal)
        IO.println("[Call Stack] jalankanInput calling hitungtotal");
        dataSewa.hitungtotal();

        input.close();

        IO.println("[Call Stack] Leaving jalankanInput");
        // Mengembalikan referensi objek ServerGame ke pemanggil (main)
        return dataSewa;
    }
}
