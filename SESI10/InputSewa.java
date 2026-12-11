import java.util.Scanner;

// Sesi 10: Polymorphism (Array Superclass & Instansiasi Subclass)
public class InputSewa {

    public ServerGame jalankanInput() {
        IO.println("[Call Stack] Starting jalankanInput");
        Scanner input = new Scanner(System.in);

        // Sesi 10: Array Polimorfik untuk menampilkan katalog seluruh Subclass
        ServerGame[] katalog = {
            new ServerMinecraft(),
            new ServerCS2(),
            new ServerSAMP()
        };

        IO.print("Masukkan nama klien: ");
        String nama = input.nextLine();

        IO.println("\nPILIHAN SERVER GAME (KATALOG POLIMORFIK)");
        for (int i = 0; i < katalog.length; i++) {
            IO.println((i + 1) + ". " + katalog[i].getjenisServer() + " - Rp " + katalog[i].gethargaperbulan());
        }

        IO.print("Masukkan pilihanmu: ");
        int pilihan = input.nextInt();

        // Referensi bertipe induk (Superclass) yang menampung objek kelas anak (Subclass)
        ServerGame dataSewa = null;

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
                IO.println("Maaf pilihanmu tidak valid");
                System.exit(0);
        }

        dataSewa.setnamaKlien(nama);

        IO.print("Masukkan Lama Sewa per Bulan: ");
        int lama = input.nextInt();

        if (lama <= 0) {
            IO.println("Minimal sewa adalah 1 bulan!");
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