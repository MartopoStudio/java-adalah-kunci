package PROYEKINDIVIDU.SESI08;

// Sesi 8: Inheritance Basic (Subclass 3)
public class ServerSAMP extends ServerGame {

    private String gamemode = "Roleplay (RP)";

    public ServerSAMP() {
        super("SAMP - RAM 4GB NVME 1GB", 4, 1, 150000);
    }

    public void infoSAMP() {
        IO.println("Detail Paket     : Gamemode " + gamemode + " | Kapasitas 100 Slot");
    }
}
