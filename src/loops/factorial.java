
// Factorial Program In Java
package loops;

import java.math.BigInteger;
import java.util.Scanner;

public class factorial {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        long n = in.nextLong();

        BigInteger fact = BigInteger.ONE;
        for (long i = 1; i<=n; i++){
            fact = fact.multiply(BigInteger.valueOf(i));
        }

        System.out.println("Factorial:" + fact);

        // For adding the result of factorial
//        int sum = 0;
//        int temp = fact;
//
//        while(temp>0){
//            int digit = temp % 10;
//            sum = sum + digit;
//            temp = temp / 10;
//        }
//        System.out.println("Sum:" + sum);
    }
}

