package Homework;
import java.util.Scanner;

public class hw3 {
    public static void main(String[] args) {

    // Calculating area of a rectangle taking user inputs for length and breadth

        double length,width,area;

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter length of rectangle: ");
        length = scan.nextDouble();

        System.out.print("Enter breadth of rectangle: ");
        width = scan.nextDouble();

        area = length * width;
        System.out.println("Area of rectangle is " + area + " cm² ");

        scan.close();
    }
}