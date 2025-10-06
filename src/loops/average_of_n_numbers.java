
// Calculate Average Of N Numbers
package loops;

import java.util.Scanner;

public class average_of_n_numbers {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        int N = in.nextInt();

        int sum = 0;
        for (int i=1; i<=N; i++){
            sum = sum + i;
        }
        double average = (double) sum / N;
        System.out.println("Sum:" + sum);
        System.out.println("Average:" + average);
    }
}
