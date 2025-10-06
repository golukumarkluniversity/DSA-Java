package JavaCollections;

import java.util.HashSet;
import java.util.Set;
                    // Set: It does not include duplicate elements or cannot take in the list
public class Learn_HashSet {
    public static void main(String[] args) {

        Set<Student> stdudentSet = new HashSet<>();

        stdudentSet.add(new Student("Anuj", 2));
        stdudentSet.add(new Student("Ramesh",4));
        stdudentSet.add(new Student("Shivam",3));

        stdudentSet.add(new Student("Rohit",2));


        Student s1 = new Student("Anuj", 2);
        Student s2 = new Student("Rohit", 2);
        System.out.println(s1.equals(s2));

        System.out.println(stdudentSet);




        // --------------- for below to learn HashSet -----------------------------------
//        Set<Integer> set = new HashSet<>();   // set: It also generate random values in list element
//
//        set.add(45);
//        set.add(14);
//        set.add(65);
//        set.add(23);
//
//        set.add(45);  // Will not add 45 as it set property not to add duplicate elements
//
//        System.out.println(set);
//
//        set.remove(45);  // to remove element from list
//        System.out.println(set);
//
//        System.out.println(set.contains(23));  // as 45 was already removed
//
//        System.out.println(set.isEmpty());  // to check it is empty or not
//
//        System.out.println(set.size());   // to get the size of list
//
//        set.clear();                // for clearing entire list
//        System.out.println(set);
    }
}
