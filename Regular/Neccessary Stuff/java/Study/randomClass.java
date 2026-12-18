package Study;
import java.util.Random;
public class randomClass {
    public static void main(String[] args){
        /*
        Here we can learn how to use the "Random" module in java

        This generates a random number from within given bounds (Excludes higher bound
        always so dont keep higher bound exactly equal to possible result) or random
        boolean value

        If no bounds are specified in case of number range, it still works just the 
        output will mostly come out exceptionally large

        let us make 1 dice 1 coin result
        */

        Random random = new Random();

        int d1;
        boolean coin;

        d1 = random.nextInt(1,7);
        coin = random.nextBoolean();

        System.out.print(d1 + ", ");

        /*
        Let's now mix it with if statements, we know that we cannot print random words from
        string without making it a character array and associating index numbers. So we make 
        the coin flip results boolean based, letting true -> heads, false -> tails
        */

        if(coin){
            System.out.print("Heads");
        }
        else{
            System.out.print("Tails");
        }
    }
}