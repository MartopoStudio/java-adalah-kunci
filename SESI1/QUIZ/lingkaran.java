import java.util.Scanner;

public class lingkaran {

    public static void main(String[] args){
        Scanner userinput = new Scanner(System.in);
        
        int r;
        double keliling, luas;
       
        System.out.print(" Jari-Jari Lingkaran : ");
        r = userinput.nextInt();
        keliling = 2 * Math.PI * r;
        luas = Math.PI * r * r;
        System.out.println("Keliling lingkaran: " + keliling);
        System.out.println("Luas lingkaran: " + luas);
    
    userinput.close();
    }
    
}
