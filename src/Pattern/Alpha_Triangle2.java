package Pattern;

import java.util.Scanner;

public class Alpha_Triangle2 {
    public static void main(String[] args) {
        int n= 1;
        for (int i=0; i<n; i++){
            for (char ch ='C'; ch>='C'-i; ch--){
                System.out.print(ch +" ");
            }
            System.out.println();
        }
    }
}
