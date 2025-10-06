package Strings;

import java.util.Scanner;

public class Reverse_a_String {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = "Geeks";
        char ch;
        String reverse = "";

        for (int i=0; i<s.length(); i++){
            ch = s.charAt(i);        // extract each character separately
            reverse = ch + reverse;
        }
        System.out.println(reverse);
    }
}
