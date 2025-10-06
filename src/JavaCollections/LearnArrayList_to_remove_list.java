package JavaCollections;

import java.util.ArrayList;
import java.util.List;

public class LearnArrayList_to_remove_list {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);
        list.add(70);
        list.add(80);

        System.out.println(list);

//        list.remove(1);      // It will remove particular index element
//        System.out.println(list);
//
//        list.remove(Integer.valueOf(30)); // This will remove position of the element
//        System.out.println(list);
//
//        list.clear();                  // This will remove all the elements from the list
//        System.out.println(list);      // Also time complexity will be BigO(n) of eb

       /* ---------------------------------
          Now let say you want set any other value at some position in list (.set)
        */

        list.set(2,1000);
        System.out.println(list);

        // To check that list contains this value or not so use (.contains)
        System.out.println(list.contains(500));


    }
}
