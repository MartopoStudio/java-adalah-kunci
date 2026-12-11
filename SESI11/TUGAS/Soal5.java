import java.util.InputMismatchException;
import java.util.Scanner;

// Latihan Pertemuan 11 - Soal 5: Praktik Ngoding (Multi-catch + Loop + finally)
public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan bulat a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan bulat b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil pembagian " + a + " / " + b + " = " + hasil);
                break; // Keluar dari loop jika pembagian berhasil

            } catch (InputMismatchException e) {
                System.out.println("Error: Input harus berupa bilangan bulat (angka)!");
                sc.nextLine(); // Membersihkan sisa input yang salah di buffer Scanner

            } catch (ArithmeticException e) {
                System.out.println("Error: Pembagian dengan nol (0) tidak diperbolehkan!");

            } finally {
                // Selalu dieksekusi pada setiap percobaan
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
