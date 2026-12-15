package Study;
import java.util.Scanner;
public class shoppingCartProgram {
    public static void main (String[] args){

        Scanner input = new Scanner(System.in);

        String foodItem = input.nextLine();
        double price = input.nextDouble();
        int quantity = input.nextInt();

        System.out.println("Item: " + foodItem);
        System.out.println("Cost per unit: " + price);
        System.out.println();
    }
}
