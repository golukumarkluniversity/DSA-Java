package Logic_Thinking;

import java.util.Scanner;

public class count_odd_even_digits {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n  = in.nextInt();

        int odd_count = 0;
        int even_count = 0;

        for(int i=1; i<=n; i++){
            if(i % 2 == 0){
                even_count ++;
            }
            else {
                odd_count++;
            }
        }
        System.out.println(odd_count + " " + even_count);
    }
}
