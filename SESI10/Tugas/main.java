package PROYEKINDIVIDU.SESI10.Tugas;

public class main {
    public static void main(String[] args){
        hewan hewan1 = new sapi("Moo", "Limousine");
        hewan hewan2 = new burung("Kicau", 1.8);
        hewan hewan3 = new ikan("Koi", "Udara laut");
    

    hewan1.setNama("Moo si sapi");

    hewan[] daftarhewan = {hewan1, hewan2, hewan3};
    
    for (hewan h : daftarhewan) {
            h.tampilkaninfo();
            // Satu perintah method yang sama (bergerak), menghasilkan 3 perilaku berbeda
            h.bergerak();
        }
    }

}
