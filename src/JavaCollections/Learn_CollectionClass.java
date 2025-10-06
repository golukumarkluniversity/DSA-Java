package JavaCollections;

import java.util.*;

public class Learn_CollectionClass {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();

        list.add(34);
        list.add(12);
        list.add(9);
        list.add(9);
        list.add(9);
        list.add(76);
        list.add(29);
        list.add(75);

//        System.out.println("Min Element: " + Collections.min(list)); // for min element
//        System.out.println("Max Element: " + Collections.max(list)); // for max element
//        System.out.println(Collections.frequency(list, 9));  // to count the frequency of element
//
//        Collections.sort(list);   --> To sort the list
      //Now if you want to sort the number but in descending order in same just add comparator

        Collections.sort(list, Comparator.reverseOrder());
        System.out.println(list);

    }
}
