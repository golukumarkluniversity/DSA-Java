package Logic_Thinking;

import java.util.Scanner;

public class Print_even_numbers_from_1_to_N {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        for (int i=1; i<=n; i++){
            if(i % 2 != 0){
                System.out.print(i + " ");
            }
        }
    }
}
