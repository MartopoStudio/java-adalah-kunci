public class ServerGame {
    
    private String namaklien;
    private String jenisServer = "";                 //Pembuatan class private (data dikunci)
    private int lamasewa;
    private double hargaperbulan = 0.0;
    private double totalharga = 0.0;


    public void setnamaKlien(String nama){
        this.namaklien = nama;
    }
    public void setjenisServer(String jenis){
        this.jenisServer = jenis;
    }
    public void setlamasewa(int lama){
        this.lamasewa = lama;
    }
    public void sethargaperbulan(double harga){
        this.hargaperbulan = harga;
    }

    public String getnamaKlien(){
        return this.namaklien;
    }
    public String getjenisServer(){
        return this.jenisServer;
    }
    public int getlamasewa(){
        return this.lamasewa;
    }
    public double gettotalharga(){
        return this.totalharga;
    }

    public void hitungtotal(){
        double hargaKotor = this.lamasewa * this.hargaperbulan;
        
        if(lamasewa >= 3){
                double diskon = hargaKotor * 0.5;
                this.totalharga = hargaKotor - diskon;                          // menambahkan fitur diskon (kode improvasi dari bu qori)
                
            }else{
                this.totalharga = hargaKotor;
            }
    }
    
}
