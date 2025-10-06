package Logic_Thinking;

import java.util.Scanner;

public class Replace_all_Zeros_in_a_number_with_five {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        /*
        Key ideas in code
            1.num % 10 → extracts the last digit.
            2. If digit is 0, replace it with 5.
            3. Multiply by place to put the digit in the correct position (1, 10, 100, …).
            4. num / 10 → removes last digit so we can process the next one.
            5. Keep building result until the number is fully converted.
         */

        int result = 0;
        int place = 1;
        while (n>0) {      // 1005 --> 1555
            int digit = n % 10;
            if (digit == 0) {
                digit = 5;           // If it is zero replace with 5
            }
            result = result + digit * place;        // rebuild the number
            place = place * 10;
            n = n / 10;
        }
        System.out.println(result);
    }
}
