package Arrays;

import java.util.Scanner;

// Question: To reverse the array
public class ReverseArray2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);  // it means 12345 --> to 54321
        int n = in.nextInt(); // Read the size of the array
        int[] arr = new int[n]; // create the array


        for(int i=0; i<n; i++){  // read input
            arr[i] = in.nextInt(); // or we can say read array input
        }

        printReverse(arr, n-1);  //
    }

    static void printReverse(int[] arr, int index){
        if(index < 0){
            return;
        }
        System.out.println(arr[index] + " ");
        printReverse(arr, index-1);
    }
}
