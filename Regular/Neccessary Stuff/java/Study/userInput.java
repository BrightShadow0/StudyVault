package Study;
import java.util.Scanner;

public class userInput {
    public static void main(String[] args) {

        // Basic experimentation with user input action to get familiar with involved syntax

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.print("What is your gpa: ");
        double gpa = scanner.nextDouble();

        System.out.print("Are you a student? (true/false): ");
        boolean isStudent = scanner.nextBoolean();

        System.out.println("");
        System.out.println("Hello, " + name + "!");
        System.out.println("You are " + age + " years old");
        System.out.println("You gpa is " + gpa);
        if(isStudent){
            System.out.println("You are enrolled as a student");
        }
        else{
            System.out.println("You are NOT enrolled");
        }
        System.out.println("");
        
        scanner.close();
    }
}