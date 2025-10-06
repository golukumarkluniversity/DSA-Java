package Logic_Thinking;

import java.math.BigInteger;
import java.util.Scanner;

public class sum_of_first_N_natural_numbers {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long n = in.nextLong();
        long sum = 0;

        for (int i=1; i<=n; i++){
            sum = n * (n+1) /2;
        }
        System.out.print(sum);
    }
}
