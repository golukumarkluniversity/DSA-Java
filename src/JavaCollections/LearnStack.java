package JavaCollections;

import java.util.Stack;

public class LearnStack {
    public static void main(String[] args) {
        Stack<String> animals = new Stack<>();

        animals.push("Lion");      // here Stack will follow LIFO which means cat came up
        animals.push("Dog");       // at last but will be removed first
        animals.push("Horse");
        animals.push("Cat");     // so when pop it removed first as it is on top

        System.out.println("Stack:" + animals);

        System.out.println(animals.peek());   // To see the top element of a Stack

        animals.pop();
        System.out.println("Stack:" + animals);

        System.out.println(animals.peek());  // Now if you see it will be Horse will be top element
                                             // using LIFO
    }
}
