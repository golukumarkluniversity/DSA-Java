package loops;

import java.util.Scanner;

public class number {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

//        for(int i=17; i<=27; i++){
//            System.out.print(i+2+ " ");
//        }

//
        int num = 5;
        for (int i = 1; i <= 10; i++) {
            int product = num * i;
            System.out.printf("%d * %d = %d\n", num, i, product);
        }


    }
}
