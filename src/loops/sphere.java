package loops;

import java.util.Scanner;

public class sphere {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);

        double PI = 3.14;
        double r = in.nextDouble();

        double volume_of_sphere = (4.0/3.0) * PI* Math.pow(r,3);
        System.out.println(volume_of_sphere);
    }
}
