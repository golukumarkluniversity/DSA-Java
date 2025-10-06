package JavaCollections;

import java.util.ArrayList;
import java.util.List;

public class LearnArrayList_to_add_list {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        System.out.println(list);

        list.add(4);             // This will add 4 at the end of the list.
        System.out.println(list);

        list.add(1,50); // This will add 50 at the index 1
        System.out.println(list);


        List<Integer> newlist = new ArrayList<>();
        newlist.add(150);                    // Now to want to new list to existing list
        newlist.add(160);

        list.addAll(newlist);
        System.out.println(list);

        System.out.println(list.get(1));


    }
}
