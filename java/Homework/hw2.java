package Homework;

public class hw2 {
    public static void main(String[] args) {

        String name = "Sheldon";
        int gta = 6;
        double pi = 3.14159;
        char gender = 'M';
        boolean isAdmin = false;
        System.out.println("");
        System.out.println(name + ", gender " + gender + ", code: " + pi + ", has gta " + gta);
        if(isAdmin){
            System.out.println(name + " has admin controls");
        }
        else{
            System.out.println(name + " has NO admin controls");
        }
        System.out.println("");

    }
}
