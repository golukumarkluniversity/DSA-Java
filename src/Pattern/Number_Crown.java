package Pattern;

import java.util.Scanner;

public class Number_Crown {
    public static void main(String[] args) {
        int n = 4;

        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){             // numbers
                System.out.print(j + " ");
            }
            int colrow= 4 * (n-i);                  // space
            for(int space=1; space<=colrow; space++){
                System.out.print(" ");
            }
            for(int j=i; j>=1; j--){             // numbers
                System.out.print(j + " ");
            }
            System.out.println();
        }



    }
}
