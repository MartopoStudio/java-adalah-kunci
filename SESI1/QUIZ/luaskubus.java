import java.util.Scanner;

public class luaskubus {
    
    public static void main(String[] args) {
            double sisi, luaspermukaan;

            Scanner userinput = new Scanner (System.in);

            System.out.print(" Masukkan panjang sisi kubus: ");
            sisi = userinput.nextDouble();

            luaspermukaan = 6 * sisi * sisi;

            System.out.println(" Luas permukaan kubus adalah " + luaspermukaan);

        userinput.close();

    }
}
