// Sesi 8 & 9: Hierarchical Inheritance (Subclass 1 yang mewarisi ServerGame)
public class ServerMinecraft extends ServerGame {

    // Atribut khusus milik paket Minecraft
    private String versiServer = "1.21.4 PaperMC";
    private int maxPlayer = 50;

    public ServerMinecraft() {
        // Mengirim data paket Minecraft ke constructor induk (ServerGame)
        super("Minecraft - RAM 10GB NVME 3GB", 10, 3, 250000);
    }

    @Override
    public void nyalakanServer() {
        IO.println("Status Server    : Menjalankan dunia Minecraft (" + versiServer + ")...");
    }

    @Override
    public void tampilkanSpesifikasi() {
        super.tampilkanSpesifikasi(); // Memanggil spesifikasi umum milik induk
        IO.println("Detail Minecraft : Engine " + versiServer + " | Max " + maxPlayer + " Pemain");
    }
}