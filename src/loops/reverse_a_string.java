
// Reverse A String In Java
package loops;

import java.util.Scanner;

public class reverse_a_string {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        String original  = in.next();
        String reversed = "";

        for(int i = original.length()-1; i>=0; i--){
            reversed = reversed + original.charAt(i);
        }

        System.out.println(reversed);



    }
}
