package Functions;

import java.util.Scanner;

public class MaxNumber {
    public static void main(String[] args) {
//        int ans = max();
//        System.out.println(ans);
        int ans = min();
        System.out.println(ans);
    }

    static int max(){
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        if(a>b && a>c){
            return a;
        }
        else if(b>a && b>c){
           return b;
        }
        else {
            return c;
        }
    }

    static int min(){
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();

        if(a<b && a<c){
            return a;
        }
        else if(b<a && b<c){
            return b;
        }
        else {
            return c;
        }
    }

}
