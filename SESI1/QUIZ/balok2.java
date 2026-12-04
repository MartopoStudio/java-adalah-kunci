import java.util.Scanner;
public class balok2 {

    public static int volume (int panjang, int lebar, int tinggi){ //tidak wajib p dan bisa pakai bahasa indonesia saja (asal gak di spasi dan tidak boleh ada penomoran )
        return panjang * lebar * tinggi;
    }

    public static void main (String[] args){
        Scanner userinput = new Scanner(System.in);

        System.out.print("Masukkan panjang balok: ");
        int panjanguser = userinput.nextInt();

        System.out.print("Masukkan lebar balok: ");
        int lebaruser = userinput.nextInt();

        System.out.print("Masukkan tinggi balok: ");
        int tinggiuser = userinput.nextInt();

        int hasilvolume = volume(panjanguser, lebaruser, tinggiuser);

        System.out.println("Volume balok adalah: " + hasilvolume);

        userinput.close(); //alternatif kalau mau nutup adalah tambahin "try (Scanner userinput = new Scanner(System.in))" di awal 
    }
}


// kunci selamat sesi 4