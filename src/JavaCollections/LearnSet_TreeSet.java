package JavaCollections;

import java.util.TreeSet;

public class LearnSet_TreeSet {
    public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>();  //TreeSet: Basically sorted the list or the element
                                                 // entered
        set.add(45);
        set.add(14);
        set.add(65);
        set.add(23);

        set.add(45);  // Will not add 45 as it set property not to add duplicate elements

        System.out.println(set);

        set.remove(45);  // to remove element from list
        System.out.println(set);

        System.out.println(set.contains(23));  // as 45 was already removed

        System.out.println(set.isEmpty());  // to check it is empty or not

        System.out.println(set.size());   // to get the size of list

        set.clear();                // for clearing entire list
        System.out.println(set);


    }
}
