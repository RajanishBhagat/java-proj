package java.collection.queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDequeDemo {
    public static void main(String[] args) {

        Deque deque = new ArrayDeque();

        // Add elements at rear (end)
        deque.add('a');
        deque.add("apple");
        deque.add("banana");
        deque.add("orange");
        deque.add(12345);
        deque.add(35.5);
        deque.add(true);

        System.out.println("Deque values: " + deque);

        // Add element at front
        deque.addFirst("Login");

        System.out.println("After addFirst: " + deque);

        // Add element at end
        deque.addLast("Logout");

        System.out.println("After addLast: " + deque);
        // Peek first element (does not remove)
        System.out.println("First element: " + deque.peekFirst());

        // Peek last element (does not remove)
        System.out.println("Last element: " + deque.peekLast());

        // Remove first element
        System.out.println("Removed first: " + deque.removeFirst());

        // Remove last element
        System.out.println("Removed last: " + deque.removeLast());

        System.out.println("Final deque: " + deque);
    }
}
