package Pattern;

import java.util.Scanner;

public class pattern_4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = 5;
        for(int row=1; row<=n; row++){
            for (int col = 1; col <= row; col++) {
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }
}
