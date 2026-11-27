// Sesi 8 & 9: Hierarchical Inheritance (Subclass 3 yang mewarisi ServerGame)
public class ServerSAMP extends ServerGame {

    private String gamemode = "Roleplay (RP)";
    private int slotPemain = 100;

    public ServerSAMP() {
        super("SAMP - RAM 4GB NVME 1GB", 4, 1, 150000);
    }

    @Override
    public void nyalakanServer() {
        IO.println("Status Server    : Memuat map San Andreas (" + gamemode + ")...");
    }

    @Override
    public void tampilkanSpesifikasi() {
        super.tampilkanSpesifikasi();
        IO.println("Detail SA-MP     : Gamemode " + gamemode + " | Kapasitas " + slotPemain + " Slot");
    }
}
