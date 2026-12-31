package java.collection.queue;


import java.util.PriorityQueue;
import java.util.Queue;

/**
 * In a PriorityQueue, you should add elements of the same data type because the queue needs to compare elements with
 * each other to decide their priority order.
 */

public class PriorityQueueDemo
{
    public static void main(String args[])
    {
        Queue queue = new PriorityQueue(); // priorityQueue contains same type of data
        queue.add("apple");
        queue.add("banana");
        queue.add("cherry");
        queue.add("orange");

       //  queue.add(123); ❌  allowed same type

        // Print Queue
        System.out.println("Queue values: " + queue);

        // Peek - get first element without removing
        System.out.println("Peek value: " + queue.peek());

        // Poll - remove first element
        System.out.println("Poll value: " + queue.poll());

        // Queue after poll
        System.out.println("After poll: " + queue);

        // Remove specific element
        queue.remove("banana");
        System.out.println("After remove banana: " + queue);

        // Check size
        System.out.println("Queue size: " + queue.size());

        // Check contains
        System.out.println("Contains cherry: " + queue.contains("cherry"));

        // Check empty
        System.out.println("Is queue empty: " + queue.isEmpty());

        // Iterate queue
        System.out.println("Queue elements:");
        for(Object value : queue){
            System.out.println(value);
        }

        // Clear queue
        queue.clear();

        System.out.println("After clear: " + queue);
    }
}
