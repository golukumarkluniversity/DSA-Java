package JavaCollections;

import java.util.Map;
import java.util.TreeMap;

public class Learn_TreeMap {
    public static void main(String[] args) {

        Map<String , Integer> numbers = new TreeMap<>();
     // In TreeMap is used to sort based on Key , Output: {Four=5, One=1, Six=6, Three=3, Two=2}
        numbers.put("One", 1);
        numbers.put("Two", 2);
        numbers.put("Three", 3);
        numbers.put("Four", 5);
        numbers.put("Six", 6);

        numbers.remove("Three");  // To remove particular key value
        System.out.println(numbers);
    }
}
