package PROYEKINDIVIDU.SESI10.Tugas;

public class hewan {
    String nama;

    protected String habitatasli;
    protected int jumlahkaki;

    public hewan(String nama, String habitatasli, int jumlahkaki){
        this.nama = nama;
        this.habitatasli = habitatasli;
        this.jumlahkaki = jumlahkaki;

    }

    public String getNama(){
        return this.nama;
    }

    public void setNama(String nama){
        this.nama = nama;
    }

    public void bergerak(){
        IO.print(this.nama + "Bergerak sesuai takdir!");
    }

    public void tampilkaninfo(){
        IO.println("Nama hewan: " + this.nama);
        IO.println("Habitat: " + this.habitatasli);
        IO.println("Jumlah kaki: " + this.jumlahkaki);
    }
}
