
// Find Ncr & Npr
package loops;

import java.util.Scanner;

public class npr_ncr {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int r = in.nextInt();

        int fact = 1;   // First step is to find the factorial
        for(int i=1; i<=n; i++){
            fact = fact * i;
        }
        // Second step is find (n-r)! => n!/(n-r)!
        int fact_n_r = 1;
         for (int i=1; i<=(n-r); i++){
             fact_n_r = fact_n_r * i;
         }

         int npr = fact / fact_n_r;

         System.out.println(npr);

    }
}
