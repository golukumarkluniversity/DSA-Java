package loops;

import java.util.Scanner;

public class Odd_EvenCount {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        while (t-->0){
            int n = in.nextInt();
            
            int even_count = 0;
            int odd_count = 0;

            for (int i = 1; i < n; i++) {
                if(n % i == 0){
                    if(i % 2 == 0){
                        even_count++;
                    }
                    else {
                        odd_count++;
                    }
                }
            }
            System.out.println(odd_count+ " " + even_count);
        }
    }
}
