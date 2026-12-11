// Latihan Pertemuan 11 - Soal 4: Penggunaan throw dan throws
public class Soal4 {

    // Method dengan deklarasi 'throws Exception' dan validasi menggunakan 'throw'
    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        // Uji kasus gagal 1: jumlah penarikan melebihi saldo
        try {
            System.out.println("=== Pengujian 1: tarikSaldo(50000, 100000) ===");
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Uji kasus gagal 2: jumlah penarikan <= 0
        try {
            System.out.println("\n=== Pengujian 2: tarikSaldo(50000, 0) ===");
            tarikSaldo(50000, 0);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Uji kasus berhasil: jumlah penarikan valid
        try {
            System.out.println("\n=== Pengujian 3: tarikSaldo(50000, 20000) ===");
            tarikSaldo(50000, 20000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
