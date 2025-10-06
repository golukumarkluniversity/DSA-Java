package loops;

import java.util.Scanner;


public class circle {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);

        double PI = 3.14;
        double radius = in.nextDouble();

        double area_of_circle = PI * Math.pow(radius,2);

        System.out.println(area_of_circle);

    }
}
