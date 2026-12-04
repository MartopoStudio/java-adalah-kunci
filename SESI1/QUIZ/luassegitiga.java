import java.util.Scanner;
public class luassegitiga {

    public static void main(String[] args) {

        Scanner userinput = new Scanner(System.in);

        int alas, tinggi;
        double luas;

        System.out.println("\t Menghitung Luas Segitiga \n ");

        System.out.print(" Inputkan Alas : ");
        alas = userinput.nextInt();

        System.out.print(" Inputkan Tinggi : ");
        tinggi = userinput.nextInt();

        luas = (alas * tinggi);


        System.out.println("\n Luas Segitiga adalah : " + luas);

    userinput.close();
        
    }
    
}
