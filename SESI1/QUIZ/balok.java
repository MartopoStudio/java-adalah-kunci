import java.util.Scanner;

public class balok {

    public static void main(String[] args){
        double panjang, lebar, tinggi, volume;
        
        Scanner userinput = new Scanner(System.in);

        System.out.print("Masukkan panjang balok: ");
        panjang = userinput.nextDouble();

        System.out.print("Masukkan lebar balok: ");
        lebar = userinput.nextDouble();

        System.out.print("Masukkan tinggi balok: ");
        tinggi = userinput.nextDouble();

        volume = (panjang * lebar * tinggi);

        System.out.println("Volume balok adalah: " + volume);

    userinput.close();
    }
    
}
