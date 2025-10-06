package Functions;

import java.util.Scanner;

public class StringExample {
    public static void main(String[]args){
//       String message = greet();
//       System.out.println(message);

        Scanner in = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = in.next();
        String personalised = mygreet(name);
        System.out.println(personalised);
    }

    static String mygreet(String name){
        String greeting = "Hello " + name;
        return greeting;
    }
}
