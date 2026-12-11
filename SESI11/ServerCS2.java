package SESI11;

// Sesi 8, 9 & 10: Hierarchical Inheritance & Polymorphism (@Override)
public class ServerCS2 extends ServerGame {

    private int tickRate = 128;
    private String region = "Singapore (SG)";

    public ServerCS2() {
        super("CS2 - RAM 8GB NVME 3GB", 8, 3, 550000);
    }

    @Override
    public void nyalakanServer() {
        IO.println("Status Server    : Membuka lobby match CS2 (" + tickRate + "-Tick)...");
    }

    @Override
    public void tampilkanSpesifikasi() {
        super.tampilkanSpesifikasi();
        IO.println("Detail CS2       : " + tickRate + "-Tick Competitive | Region " + region);
    }

    @Override
    public String getFasilitasTambahan() {
        return "Anti-Cheat VAC + FastDL Custom Map";
    }
}