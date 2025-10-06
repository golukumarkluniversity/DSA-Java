package Logic_Thinking;

import java.util.Scanner;

public class product_of_digits {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int product = 1;
        int sum = 0;

        for (int i=1; i<=n; i++){
            int digit = n % 10;
            sum =  sum + digit;
            product = product * digit;
            n = n/10;
        }
        System.out.println(product + " " + sum);
    }
}
