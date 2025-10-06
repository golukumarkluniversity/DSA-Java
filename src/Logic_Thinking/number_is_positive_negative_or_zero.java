package Logic_Thinking;

import java.util.Scanner;

public class number_is_positive_negative_or_zero {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        if(n>0){
            System.out.println("Positive");
        } else if (n<0) {
            System.out.println("Negative");
        }
        else {
            System.out.println("Zer0");
        }
    }
}
