import java.util.Scanner;
public class volumekerucut {
    
    public static void main(String[] args){
        Scanner userinput = new Scanner(System.in);

        double jari, tinggi, volume;

        System.out.print("Masukkan jari - jari kerucut: ");
        jari = userinput.nextDouble();

        System.out.print("Masukkan Tinggi kerucut: ");
        tinggi = userinput.nextDouble();

        volume = Math.PI * jari * jari * tinggi / 3;
        
        System.out.println("Volume kerucut adalah: " + volume);

    userinput.close();
    }
    
}
