package MathforDSA;

import java.util.Scanner;

import static java.lang.Math.sqrt;


public class Prime_or_not {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        if(n<=1){
            System.out.println("Not Prime");
            return;
        }

        for (int i=2; i<=sqrt(n); i++){
            if(n % i == 0){
                System.out.println("Not Prime");
                return;
            }

        }
        System.out.println("Prime");
    }
}
