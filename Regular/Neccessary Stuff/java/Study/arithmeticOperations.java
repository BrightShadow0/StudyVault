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

        /* Increment and decrement operators 
        operator then variable -> complete updation first then do process (minus - pre decrement, plus - pre increment)
        variable then operator -> complete process first then do updation (minus - post decrement, plus - post increment)
        */
       
        int a = 10;
        // a++;
        // ++a;
        // a--;
        --a;
        System.out.println(a);

        /* 
        Operator priority order: Bracket > Order > Division/Multiplication > Addition/Subtraction 
        and we move from Left to Right always
        */
       
        int v = 3;
        double b = 4.8;
        double result = (v++ * 4 + (int) b / 2) % 5 + 15.0 / (v * 2) - --v / 2;
        System.out.println(result);

    }
}
