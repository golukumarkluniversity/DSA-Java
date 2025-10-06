package JavaCollections;

import java.util.Arrays;

public class Learn_ArrayClass {
    public static void main(String[] args) {

//        int[]numbers = {1,2,3,4,5,6,7,8,9,10};
//        int index = Arrays.binarySearch(numbers, 4);  --> For Searching the index number
//
//        System.out.println("The index of element 4 is: " + index);

        Integer[] numbers = {10,3,2,9,6,7,4,55,6,3,67,78};
        Arrays.sort(numbers);

        Arrays.fill(numbers, 12);  // To fill the value in the array
        for(int i:numbers){
            System.out.print(i + " ");
        }


    }
}
