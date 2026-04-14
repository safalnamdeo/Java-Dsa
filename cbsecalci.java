
import java.util.Scanner;
public class cbsecalci {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your physics marks: ");
        int physics = scan.nextInt();
        System.out.println("Enter your English marks: ");
        int English = scan.nextInt();
        System.out.println("Enter your Hindi marks: ");
        int Hindi = scan.nextInt();
        System.out.println("Enter your Maths marks: ");
        int Maths = scan.nextInt();
        System.out.println("Enter your Chemistry marks: ");
        int Chemistry = scan.nextInt();

        float percentage = ((physics + English + Hindi + Maths + Chemistry)/500.0f)*100;
        System.out.println("percentage : ");
        System.out.println(percentage);
        
    }
    
}
