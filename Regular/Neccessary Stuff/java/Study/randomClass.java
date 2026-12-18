package Study;
import java.util.Random;
public class randomClass {
    public static void main(String[] args){
        /*
        This generates a random number from within given bounds (Excludes higher bound
        always so dont keep higher bound exactly equal to possible result)

        If no bounds are specified, it still works

        let us make a 3 dice roll result test
        */
        Random random = new Random();

        int d1,d2,d3;
        d1 = random.nextInt(1,101);
        d2 = random.nextInt(1,101);
        d3 = random.nextInt(1,101);
    

        System.out.println(d1 + ", " + d2 + ", " + d3);
    }
}