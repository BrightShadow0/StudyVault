package Study;
public class arithmeticOperations {
    public static void main(String[] args) {

        int x = 179;
        int y = 34;
        int z;

        /* These are standard notations, and how we save the action of two variables in a third variable */

        // z = x + y;
        // z = x - y;
        // z = x * y;
        // z = x / y;
        z = x % y;

        System.out.println(z);

        /* Now we move to Augmented Assignment Operators

        Instead of writing an entire arithmetic equation, we can condense it using Augmented Assignment Operators ( " += "," -= "," *= ",etc.)
        eg. 
        Standard method, saving value of x + y in z:
        z = x + y;
        Saving it directly in one of the involved variables (say, x):
        x = x + y;
        Condensed form of above equation (augmented assignment):
        x += y;
        */

        // x += y;
        // x -= y;
        // x *= y;
        // x /= y;
        x %= y;

        System.out.println(x);

        // You can check result by un-commenting mutually similar operator functions and see that either approach works.
    }
}
