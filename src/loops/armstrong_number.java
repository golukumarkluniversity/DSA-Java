
// Armstrong Number In Java
package loops;

import java.util.Scanner;

public class armstrong_number {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();

        int original_num = num; // To later use for == i.e Armstrong or not
        // original_num stores the number before the loop.
        int sum = 0;
        // Step 1: Count the digits
        int n = String.valueOf(num).length();
        // Step 2: Extract the digits and raise to the power n
        while (num>0){
            int digit = num % 10;
            sum = sum + (int) Math.pow(digit,n);
            num = num / 10; // because if we compare after loop num = 0 so give false
        }                   // result

        if(original_num == sum){
            System.out.println("Armstrong Number");
        }
        else {
            System.out.println("Not a Armstrong Number");
        }
    }
}
