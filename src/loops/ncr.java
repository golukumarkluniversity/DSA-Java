
// Find Ncr & Npr
package loops;

import java.util.Scanner;

public class ncr {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt(); // Step 1: find ncr = n!/r!*(n-r)!
        int r = in.nextInt();
        // calculate n!
        int fact_n = 1;
        for (int i=1; i<=n; i++){
            fact_n = fact_n * i;
        }
        // calculate r!
        int fact_r = 1;
        for (int i=1; i<=r; i++){
            fact_r = fact_r * i;
        }
        // calculate (n-r)!
        int fact_n_r = 1;
        for (int i=1; i<=(n-r); i++){
            fact_n_r = fact_n_r * i;
        }

        int ncr = fact_n / (fact_r * fact_n_r);
        System.out.println(ncr);


    }
}
