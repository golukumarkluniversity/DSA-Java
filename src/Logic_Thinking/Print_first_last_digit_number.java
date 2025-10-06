package Logic_Thinking;

import java.util.Scanner;

public class Print_first_last_digit_number {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        int digit = n % 10;

        while(n>=10){
            n = n / 10;
        }
        System.out.print("last digit:" + digit + " "+  "first digit:"+ n);

    }
}
