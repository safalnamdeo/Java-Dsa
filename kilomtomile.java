import java.util.Scanner;

public class kilomtomile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter distance in kilometers: ");
        float kilometer = sc.nextFloat();

        // Conversion factor
        float miles = kilometer * 0.621371f;

        System.out.println("Conversion in miles = " + miles);

        sc.close();
    }
}