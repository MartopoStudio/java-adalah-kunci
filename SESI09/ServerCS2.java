package PROYEKINDIVIDU.SESI09;

// Sesi 9: Inheritance Details (@Override & super.method())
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
}
