
// Take integer inputs till the user enters 0 and print the sum of all numbers
// (HINT: while loop)
package loops;

import java.util.Scanner;

public class sum_of_number {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);


        int sum = 0;
        while (true){
            System.out.println("Enter the number:");
            int n = in.nextInt();


            if(n == 0){
                break;
            }

            sum = sum + n;

        }
        System.out.println(sum);
    }
}
