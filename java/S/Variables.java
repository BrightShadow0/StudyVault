package S;

public class Variables {
    public static void main(String[] args) {

/* Here we see how Primitive variables are defined and the data types involved */

        int age;
        int year;
        int quantity;

        age = 30;
        year = 2025;
        quantity = 1;

        double price = 7500000;
        double price2 = 10;
        double gpa = 3.5;
        double temperature = -12.5;

        char grade = 'A';
        char symbol = '!';
        char currency = '₹';

        boolean isStudent = false;
        boolean forSale = false;
        boolean isOnline = true;

/* Here we see how Reference variables are defined and the data types involved */

        String name = "Dummy-1";
        String strConcat = "Tester";
        String car = "Ford Mustang";
        String mail = "TesterMail3@example.com";

// Outputs are printed below

        System.out.println("");

        System.out.println(age);
        System.out.println(year);
        System.out.println(quantity);

        System.out.println(price);
        System.out.println(price2);
        System.out.println(gpa);
        System.out.println(temperature);

        System.out.println(grade);
        System.out.println(symbol);
        System.out.println(currency);

        System.out.println(isStudent);
        System.out.println(forSale);
        System.out.println(isOnline);

        System.out.println(name);
        System.out.println("Hello, this is " + strConcat + " and I am going\nto check this code now!");
        System.out.println(mail);
        System.out.println(car);
        System.out.println("\nHello " + name + "! I am " + strConcat + ".\nMail me my " + car + " images at " + mail + ", will you?");
        System.out.println("Regarding the price, it is " + currency + price);

        System.out.println("");
    }
}