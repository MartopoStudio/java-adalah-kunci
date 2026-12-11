package PROYEKINDIVIDU.SESI08;

// Sesi 8: Inheritance Basic (Subclass 1)
public class ServerMinecraft extends ServerGame {

    private String versiServer = "1.21.4 PaperMC";

    public ServerMinecraft() {
        super("Minecraft - RAM 10GB NVME 3GB", 10, 3, 250000);
    }

    public void infoMinecraft() {
        IO.println("Detail Paket     : Engine " + versiServer + " | Max 50 Pemain");
    }
}
