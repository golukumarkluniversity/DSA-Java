package JavaCollections;

import java.util.LinkedList;
import java.util.Queue;

public class LearnLinkedList_Queue {
    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>(); // differ from
        queue.offer(12); // offer: It is used to put elements in the queue (means add)
        queue.offer(24);
        queue.offer(36);
        queue.offer(37);

        System.out.println(queue);

        System.out.println(queue.poll()); //poll:It is used to queue to (remove) elements & return that
        System.out.println(queue);

        System.out.println(queue.peek()); //peek: It tells us which element is ready to come out
    }
}
