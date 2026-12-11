package PROYEKINDIVIDU.SESI08;

// Sesi 8: Inheritance Basic (Subclass 2)
public class ServerCS2 extends ServerGame {

    private int tickRate = 128;

    public ServerCS2() {
        super("CS2 - RAM 8GB NVME 3GB", 8, 3, 550000);
    }

    public void infoCS2() {
        IO.println("Detail Paket     : " + tickRate + "-Tick Competitive | Region SG");
    }
}
