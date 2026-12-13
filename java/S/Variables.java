package S;

import java.util.ArrayList;

public class Variables {
    public static void main(String[] args) {
        
        System.out.println("\nPrimitive variables and data types:");

        int Integer = 100;
        System.out.println(Integer);

        double Decimal = 3.14159;
        System.out.println(Decimal);

        char Character = 'a';
        System.out.println(Character);

        boolean bool = true;
        System.out.println(bool);

        System.out.println("\nReference variables and data types: ");

        int[] array = {10, 20, 30};
        System.out.println(array[1]);

        String text = "Hello";
        System.out.println(text.length());

        ArrayList<String> list = new ArrayList<>();
        list.add("String of text");
        System.out.println(list.get(0));

        System.out.println("\n");
    }
}