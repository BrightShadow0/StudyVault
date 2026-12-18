package Study;
import java.util.Scanner;
public class mathClass {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        /* Here we will see various functions present in Math class */

        double result;
        double n1,n2;

        System.out.println("Enter number 1: ");
        n1 = scanner.nextDouble();
        System.out.println("Enter number 2: ");
        n2 = scanner.nextDouble();

        result = Math.pow(n1, n2);
        scanner.close();
    }
}