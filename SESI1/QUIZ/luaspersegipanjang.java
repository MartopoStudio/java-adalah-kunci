import java.util.Scanner;
public class luaspersegipanjang {

    public static void main(String[] args) {

        Scanner userinput = new Scanner(System.in);

        int panjang, lebar;
        double luas;

        System.out.println("\t Menghitung Luas Persegi Panjang \n");

        System.out.print(" Menghitung Panjang: ");
        panjang = userinput.nextInt();

        System.out.print(" Menghitung Lebar: ");
        lebar = userinput.nextInt();

        luas = (panjang * lebar);


        System.out.println(" Luas Persegi Panjang adalah: " + luas);

    userinput.close();
    }
    
}
