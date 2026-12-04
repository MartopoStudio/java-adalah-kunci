package PROYEKINDIVIDU.SESI10.Tugas;

public class ikan extends hewan {
    private String jenisAir;

public ikan(String nama, String jenisAir){
        super(nama, "Darat", 0);
        this.jenisAir = jenisAir;
}
public String getJenisAir(){
    return this.jenisAir;
}

@Override 
public void bergerak(){
        IO.println("Habitat: " + getNama() + " ada di " + habitatasli + " Berjalan menggunakan " + jumlahkaki + " Kaki " + " karena menggunakan sirip ");
    }
}
