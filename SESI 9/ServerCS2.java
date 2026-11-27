// Sesi 8 & 9: Hierarchical Inheritance (Subclass 2 yang mewarisi ServerGame)
public class ServerCS2 extends ServerGame {

    // Atribut khusus milik paket CS2
    private int tickRate = 128;
    private String region = "Singapore (SG)";

    public ServerCS2() {
        // Mengirim data paket CS2 ke constructor induk (ServerGame)
        super("CS2 - RAM 8GB NVME 3GB", 8, 3, 550000);
    }

    @Override
    public void nyalakanServer() {
        IO.println("Status Server    : Membuka lobby match CS2 (" + tickRate + "-Tick)...");
    }

    @Override
    public void tampilkanSpesifikasi() {
        super.tampilkanSpesifikasi(); // Memanggil spesifikasi umum milik induk
        IO.println("Detail CS2       : " + tickRate + "-Tick Competitive | Region " + region);
    }
}