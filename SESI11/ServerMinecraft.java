package SESI11;

// Sesi 8, 9 & 10: Hierarchical Inheritance & Polymorphism (@Override)
public class ServerMinecraft extends ServerGame {

    private String versiServer = "1.21.4 PaperMC";
    private int maxPlayer = 50;

    public ServerMinecraft() {
        super("Minecraft - RAM 10GB NVME 3GB", 10, 3, 250000);
    }

    @Override
    public void nyalakanServer() {
        IO.println("Status Server    : Menjalankan dunia Minecraft (" + versiServer + ")...");
    }

    @Override
    public void tampilkanSpesifikasi() {
        super.tampilkanSpesifikasi();
        IO.println("Detail Minecraft : Engine " + versiServer + " | Max " + maxPlayer + " Pemain");
    }

    @Override
    public String getFasilitasTambahan() {
        return "Auto-Backup World Harian + Subdomain play.servermc.id";
    }
}