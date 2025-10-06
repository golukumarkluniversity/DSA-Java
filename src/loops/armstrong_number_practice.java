package loops;

// To understand the Armstrong Number which means 153, so total count = 3; now 1^3+5^3+3^3 = 153
// else if not equal then not a armstrong

import java.util.Scanner;

public class armstrong_number_practice {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        int original = n;

        int digits = String.valueOf(n).length(); // to count the number of digits

        int sum = 0;
        while(n>0){
            int digit = n % 10;
            sum = sum + (int) Math.pow(digit, digits);
            n = n / 10;
        }

        if(original == sum){
            System.out.println("True");
        }
        else {
            System.out.println("False");
        }
    }
}
