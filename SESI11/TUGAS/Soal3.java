import java.util.InputMismatchException;
import java.util.Scanner;

// Latihan Pertemuan 11 - Soal 3: Debugging (Perbaikan 2 Bug)
public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break; // Keluar dari loop jika input angka valid
            } catch (InputMismatchException e) {
                // Perbaikan 1: Catch spesifik (InputMismatchException) diletakkan SEBELUM catch umum (Exception)
                System.out.println("Harus berupa angka!");
                // Perbaikan 2: Membersihkan buffer Scanner agar tidak terjadi infinite loop
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Terjadi error lain: " + e.getMessage());
                sc.nextLine();
            }
        }

        sc.close();
    }
}
