package PROYEKINDIVIDU.SESI10.Tugas;

public class burung extends hewan {
    private double rentangsayap;

public burung(String nama, double rentangsayap){
        super(nama, "Perairan", 2);
        this.rentangsayap = rentangsayap;
}
public double getRentangsayap(){
    return this.rentangsayap;
}

@Override 
public void bergerak(){
        IO.println("Habitat: " + getNama() + " ada di " + habitatasli + " Berenang menggunakan " + jumlahkaki + " Sayap ");
    }
}
