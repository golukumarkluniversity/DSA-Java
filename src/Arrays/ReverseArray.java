package Arrays;

import java.util.Scanner;

// Question: To Reverse the array
public class ReverseArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt(); // reading the array
        int[] arr = new int[n]; // creating the array

        for(int i=0; i<n; i++){
            arr[i] = in.nextInt();  // to access the array
        }

        printReverse(arr, n-1);
    }

    static void printReverse(int[] arr, int index){
        if(index < 0){
            return;         // Base: if index < 0
        }

        System.out.print(arr[index] + " ");
        printReverse(arr, index-1);
    }
}
