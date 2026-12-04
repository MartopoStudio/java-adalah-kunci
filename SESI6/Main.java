//Sesi 2: Tipe data, Variable, Method, Ekspresi
//Sesi 3: Control Statement
//Sesi 4: Function & Parameter
//Sesi 5 & 6: Encapsulation (concept)
public class Main {


    //Penghilangan (public static) agar lebih pendek 
    void cetakStruk(ServerGame data){ //Penghilangan (public static) agar lebih pendek
            IO.println("STRUK PENYEWAAN SERVER");
            IO.println("Nama Penyewa: " + data.getnamaKlien());
            IO.println("Paket Server: " + data.getjenisServer());
            IO.println("Durasi Sewa: " + data.getlamasewa() + " Bulan");                  //hubungan antara Method dan Parameter
                                       //Method gak balikin nilai dan cuma jalanin program

        if(data.getlamasewa() >= 3){
            IO.println("Selamat kamu mendapatkan diskon");
        }
        IO.println("Total Biaya: " + data.gettotalharga());
        IO.println("Terimakasih sudah menggunakan layanan kami!");
    }
    void main() { //Penghilangan (public static) agar lebih pendek
            
            InputSewa prosesInput = new InputSewa();
            
            ServerGame hasilData = prosesInput.jalankanInput(); 
            
            cetakStruk(hasilData); 
    }
}
