package Study;

import java.util.Scanner;

public class userInput2 {
    public static void main(String[] args) {

    /* When a string of text or array is accepted after an integer, after program accepts
    integer input, and you hit enter, the code accepts the newline character as input of the
    string variable, thus not letting you give an entry. given below is a sample code with
    output.

    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter your age: ");
    int age = scanner.nextInt();

    System.out.print("Enter your favorite color: ");
    String color = scanner.nextLine();

    System.out.println("Your age is " + age);
    System.out.println("Your favorite color is " + color);

    scanner.close();

    Output:
    Enter your age: 18
    Enter your favorite color: Your age is 18
    Your favorite color is

    To fix this, you can add a 'scanner.nextLine();' after the int declaration
    */
        Scanner scanner = new Scanner(System.in);
    System.out.print("Enter your age: ");
    int age = scanner.nextInt();
    scanner.nextLine();

    System.out.print("Enter your favorite color: ");
    String color = scanner.nextLine();

    System.out.println("Your age is " + age);
    System.out.println("Your favorite color is " + color);

    scanner.close();
    
    }
}