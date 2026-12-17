package Study;
import java.util.Scanner;
public class ifStatements {
    public static void main (String[] args){
/*
if performs code block 'if' condition is true, when it is not, it moves to 'else'
single equal to => assignment operator. Whenn it's a condition, we use double equals sign
*/
        String name;
        int age;
        Boolean isStudent;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your name: ");
        name = input.nextLine();

        System.out.print("Enter your age: ");
        age = input.nextInt();

        System.out.print("Are you a student? (true/false): ");
        isStudent = input.nextBoolean();

        System.out.println("");
        // Name Check

        if(name.isEmpty()) {
            System.out.println("You didn't enter your name");
        }
        else {
        System.out.println("Hello, " + name + "!");
        }

        //Age Check

        if(age >= 65) {
            System.out.println("you are a senior");
        }
        else if(age >= 18) {
            System.out.println("you are an adult");
        }

        else if (age == 0) {
            System.out.println("You are a baby");
        }

        else if (age < 0) {
            System.out.println("You aren't born yet");
        }

        else {
            System.out.println("you are a kid");
        }
        //Student status check

        if(isStudent){
            System.out.println("You are a student");
        }
        else{
            System.out.println("You are not a student");
        }

        System.out.println("");
        input.close();
    } 
}
