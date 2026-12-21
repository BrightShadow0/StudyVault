package Homework;
import java.util.Scanner;
public class hw4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);

        double a;
        double b;
        double c;

        System.out.print("Enter length of side A (units): ");
        a = scanner.nextDouble();

        System.out.print("Enter length of side B (units): ");
        b = scanner.nextDouble();

        c = Math.sqrt( (Math.pow(a,2)) + (Math.pow(b,2)));
        System.out.println("Length of Side C (hypotenuse) is " + c + " units");

        scanner.close();
    }
}