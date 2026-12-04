package PROYEKINDIVIDU.SESI10.Tugas;

public class sapi extends hewan {
    private String ras;

public sapi(String nama, String ras){
        super(nama, "Udara", 4);
        this.ras = ras;
}

public String getRas(){
    return this.ras;
}

@Override 
public void bergerak(){
        IO.println("Habitat: " + getNama() + " Ras " + ras + " Terbang menggunakan " + jumlahkaki + " Kaki ");
    }

}
