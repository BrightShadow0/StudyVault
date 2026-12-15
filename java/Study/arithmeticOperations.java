package Study;
import java.util.Scanner;
public class arithmeticOperations {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        double x,y,add,sub1,sub2,prod,div1,div2;

        System.out.print("Enter Value 1: ");
        x = scan.nextInt();

        System.out.print("Enter Value 2: ");
        y = scan.nextInt();

        add = x + y;
        prod = x * y;
        sub1 = x - y;
        sub2 = y - x;
        div1 = x/y;
        div2 = y/x;

        System.out.println("\nsum of " + x + " and " + y + " is " + z);
        System.out.println("");

    }
}
