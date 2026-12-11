// Latihan Pertemuan 11 - Soal 2: Identifikasi Jenis Exception
// Program demonstrasi untuk membuktikan nama class Exception pada keempat kasus
public class Soal2 {
    public static void main(String[] args) {
        // Kasus 1: Pembagian bilangan bulat dengan nol
        try {
            int hasil = 15 / 0;
            System.out.println(hasil);
        } catch (Exception e) {
            System.out.println("1. 15 / 0 -> " + e.getClass().getSimpleName() + " (" + e.getClass().getName() + ")");
        }

        // Kasus 2: Pemanggilan method pada objek bernilai null
        try {
            String nama = null;
            System.out.println(nama.length());
        } catch (Exception e) {
            System.out.println("2. nama.length() saat null -> " + e.getClass().getSimpleName() + " (" + e.getClass().getName() + ")");
        }

        // Kasus 3: Konversi String non-numerik menjadi int
        try {
            int nilai = Integer.parseInt("sepuluh");
            System.out.println(nilai);
        } catch (Exception e) {
            System.out.println("3. Integer.parseInt(\"sepuluh\") -> " + e.getClass().getSimpleName() + " (" + e.getClass().getName() + ")");
        }

        // Kasus 4: Akses indeks array di luar ukuran array
        try {
            int[] data = {1, 2};
            System.out.println(data[5]);
        } catch (Exception e) {
            System.out.println("4. data[5] pada array panjang 2 -> " + e.getClass().getSimpleName() + " (" + e.getClass().getName() + ")");
        }
    }
}
