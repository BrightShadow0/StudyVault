package Study;
import java.util.Scanner;
public class shoppingCartProgram {
    public static void main (String[] args){

        // A simple shopping cart program
        
        Scanner input = new Scanner(System.in);

        System.out.print("What item would you like to buy? : ");
        String foodItem = input.nextLine();
        System.out.print("Enter per unit price : ");
        double price = input.nextDouble();
        System.out.print("How many would you like? : ");
        int quantity = input.nextInt();

        System.out.println("\nYou have bought " + quantity + " " + foodItem + "/s");
        System.out.println("Your total is ₹" + price*quantity);

        input.close();
    }
}
