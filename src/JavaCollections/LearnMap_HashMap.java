package JavaCollections;

import java.util.HashMap;
import java.util.Map;

public class LearnMap_HashMap {
    public static void main(String[] args) {

        Map<String, Integer> numbers = new HashMap<>();

        numbers.put("One", 1);
        numbers.put("Two", 2);
        numbers.put("Three", 3);
        numbers.put("Four", 4);
        numbers.put("Five", 5);

//        numbers.put("Two", 23); --> Do not use this as it overrides the value
//          if(!numbers.containsKey("Two")){
//              numbers.put("Two", 23);      // --> We can use this or below
//          }
//        numbers.putIfAbsent("Two", 23);     // Or we can use this
        System.out.println(numbers);
        System.out.println(numbers.containsValue(3)); // To check map contains this value or not

        System.out.println(numbers.isEmpty());
/*
        for(Map.Entry<String, Integer> e: numbers.entrySet()){
            System.out.println(e);

            System.out.println(e.getKey());      ----> This is for our iteration of 3 ways
            System.out.println(e.getValue());
        }

        for(String key: numbers.keySet()){
            System.out.println(key);
        }

        for (Integer value: numbers.values()){
            System.out.println(value);
        }
*/


    }
}
