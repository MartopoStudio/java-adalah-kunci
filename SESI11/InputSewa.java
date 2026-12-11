package SESI11;

import java.util.InputMismatchException;
import java.util.Scanner;

// Sesi 11: Exception Handling pada proses input Scanner
public class InputSewa {

    public ServerGame jalankanInput() throws InputMismatchException, IllegalArgumentException {
        IO.println("[Call Stack] Starting jalankanInput");
        Scanner input = new Scanner(System.in);

        try {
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

            IO.print("Masukkan pilihanmu (1-3): ");
            int pilihan = input.nextInt();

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
                    // Melempar exception jika angka menu di luar 1-3
                    throw new IllegalArgumentException("Pilihan menu (" + pilihan + ") tidak valid! Pilih 1, 2, atau 3.");
            }

            // Otomatis melempar IllegalArgumentException jika nama kosong
            dataSewa.setnamaKlien(nama);

            IO.print("Masukkan Lama Sewa per Bulan: ");
            int lama = input.nextInt();

            // Otomatis melempar IllegalArgumentException jika lama <= 0
            dataSewa.setlamasewa(lama);

            IO.println("[Call Stack] jalankanInput calling hitungtotal");
            dataSewa.hitungtotal();

            IO.println("[Call Stack] Leaving jalankanInput");
            return dataSewa;

        } catch (InputMismatchException e) {
            // Menangkap error jika user memasukkan huruf/karakter saat diminta angka
            throw new InputMismatchException("Input harus berupa angka bulat yang valid!");
        } finally {
            // Blok finally selalu dieksekusi baik transaksi berhasil maupun gagal
            IO.println("[Finally] Menutup resource Scanner...");
            input.close();
        }
    }
}
