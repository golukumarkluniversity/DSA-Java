
// Take integer inputs till the user enters 0 and print the largest number from all.
package loops;

import java.util.Scanner;

public class largestno {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);

        int largest = Integer.MIN_VALUE; //  Start with smallest possible number
        while (true){
            int n = in.nextInt();

            if(n == 0){
                break;
            }

            largest = Math.max(largest, n);


        }
        System.out.println(largest);

    }
}
