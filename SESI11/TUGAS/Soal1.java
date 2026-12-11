// Latihan Pertemuan 11 - Soal 1: Tebak Output (try, catch, finally)
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            // Baris di bawah ini memicu ArrayIndexOutOfBoundsException (indeks valid hanya 0, 1, 2)
            System.out.println(angka[3]);
            // Baris "B" dilewati karena alur langsung melompat ke blok catch
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            // Blok finally selalu dieksekusi baik terjadi exception maupun tidak
            System.out.println("D");
        }
        // Program tetap berlanjut karena exception sudah ditangani dengan baik
        System.out.println("E");
    }
}
