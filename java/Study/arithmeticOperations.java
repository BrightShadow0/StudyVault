package Study;
import java.util.Scanner;
public class arithmeticOperations {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        double x,y;

        System.out.print("\nEnter Value 1: ");
        x = scan.nextDouble();

        System.out.print("Enter Value 2: ");
        y = scan.nextDouble();

        double add = x + y;
        double prod = x * y;
        double sub1 = x - y;
        double sub2 = y - x;
        double div1 = x/y;
        double div2 = y/x;

        System.out.println("\naddition of " + x + " and " + y + " is " + add);
        System.out.println("product of " + x + " and " + y + " is " + prod);
        System.out.println("subtraction of " + x + " by " + y + " is " + sub1);
        System.out.println("subtraction of " + x + " from " + y + " is " + sub2);
        System.out.println("division of " + x + " over " + y + " is " + div1);
        System.out.println("division of " + y + " over " + x + " is " + div2 + "\n");

        scan.close();
    }
}
