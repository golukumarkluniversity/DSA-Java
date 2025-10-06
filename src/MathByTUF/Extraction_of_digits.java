package MathByTUF;

import java.util.Scanner;

public class Extraction_of_digits {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        while (n > 0){
            int lastdigit = n % 10;
            System.out.print(lastdigit);
            n = n / 10;
        }

    }
}
