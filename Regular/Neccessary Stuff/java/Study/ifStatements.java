package Study;
import java.util.Scanner;
public class ifStatements {
    public static void main (String[] args){
/*
if performs code block if condition is true
single equal to => assignment action. hence if its a condition, we use double equals sign
*/
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = input.nextInt();

        if(age >= 18) {
            System.out.println("you are an adult");
        }

        else if (age < 0) {
            System.out.println("You aren't born yet");
        }

        else if (age == 0) {
            System.out.println("You are a baby");
        }

        else {
            System.out.println("you are a kid");
        }

        input.close();
    } 
}
