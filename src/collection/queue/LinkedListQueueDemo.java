package java.collection.queue;

import java.util.LinkedList;
import java.util.Queue;

/**
 * A Queue in Java is an interface that represents a java.collection designed to hold elements before processing.
 * It follows the FIFO (First-In-First-Out) principle, meaning the element added first is removed first.
 *
 */
public class LinkedListQueueDemo
{
    public static void main(String[] args)
    {

        Queue queue = new LinkedList();
        queue.add('a');
        queue.add("apple");
        queue.add("banana");
        queue.add("cherry");
        queue.add(12345);
        queue.add(35.5);
        queue.add(true);

        System.out.println("Size of the queue: " + queue.size());
        System.out.println("Elements of the queue: " + queue);

        for(Object que : queue)
        {
            System.out.println(que);
        }

        System.out.println("Removed element: " + queue.remove());

        System.out.println("Elements of the queue: " + queue);

        System.out.println("Does the queue contain banana? " + queue.contains("banana"));



    // Other Example :
        Queue<String> myqueue = new LinkedList<>();

        myqueue.add("Payment");
        myqueue.add("Transfer");
        myqueue.add("Account");

    // poll() retrieves and removes the head element from the Queue.  If the Queue is empty, it returns null.

        System.out.println("Before poll: " + myqueue);                //  Output : [Payment, Transfer, Account]
        System.out.println("Removed element: " + myqueue.poll());      //  Output : Head element: Payment
        System.out.println("After poll: " + myqueue);

    // peek() retrieves the head element from the Queue but does not remove it. If the Queue is empty, it returns null.

        System.out.println("Before peek: " + myqueue);             //  Output : Before peek: [Payment, Transfer, Account]
        System.out.println("Head element: " + myqueue.peek());     //  Output : Head element: Payment
        System.out.println("After peek: " + myqueue);              //  Output : After peek: [Payment, Transfer, Account]

    }
}
