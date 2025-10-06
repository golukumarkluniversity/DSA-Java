package BitManipulationByStriver;

import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int sum = 0;

        for(int i=1; i<=n; i++){
            int cube = (i * i * i);
            sum = sum + cube;
        }

        System.out.println(sum);
    }
}
