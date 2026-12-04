import java.util.Scanner;
public class tabung {
    public static void main(String[] args){
        Scanner userinput = new Scanner(System.in);
        
        System.out.print(" Masukkan jari-jari tabung: ");
        double r = userinput.nextDouble();

        System.out.print(" Masukkan tinggi tabung: ");
        double t = userinput.nextDouble();

        double volume = Math.PI * r * r * t;
        double luaspermukaan = 2 * Math.PI * r * (r + t);
        
        System.out.println(" Volume tabung adalah: " + volume);
        System.out.println(" Luas Permukaan tabung adalah: " + luaspermukaan);

    userinput.close();    
    }
    
}
