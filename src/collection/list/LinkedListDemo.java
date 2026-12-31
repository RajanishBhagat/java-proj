package java.collection.list;

import java.util.LinkedList;
import java.util.List;

/**
 * LinkedList is a class that implements both List and Deque interfaces.
 * It stores elements in a doubly linked list structure, where each node contains.
 *              [ Previous | Data | Next ]
 * Example :   null <- A <-> B <-> C -> null
 * Each element (node) keeps:
 *       Reference to the previous node
 *       Actual data
 *       Reference to the next node
 *
 * LinkedList is used when you need frequent insertion and deletion of elements, especially at the beginning or middle of a java.collection.
 *
 *
 * Live Example : Browser history (Back/Forward) =>  Google <-> YouTube <-> Amazon
 *                Music playlist => Song A <-> Song B <-> Song C
 *                LRU Cache (Least Recently Used Cache) => Web caching, Database caching, API response caching
 *
 * It stores elements as nodes connected using links and allows insertion and deletion of elements efficiently.
 *
                     Collection
                       |
                     List
                      |
                     LinkedList


                     Collection
                       |
                     Queue
                       |
                     Deque
                       |
                     LinkedList


 *
 */
public class LinkedListDemo
{
    public static void main(String[] args) {

        // Create LinkedList
        LinkedList<String> list = new LinkedList<>();

        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");

        System.out.println("LinkedList: " + list);

        List newlist = new LinkedList();
        newlist.addAll(list);


        List superList = new LinkedList();
        superList.addAll(superList.size(),list);
        superList.add("RAJSOMARAMYA");
        superList.addAll(0,newlist);
       superList.addAll(list);

        System.out.println("SUPER LIST. ==>> " + superList );


        System.out.println("New List: " + newlist);

        // addFirst() - Add at beginning
        list.addFirst("Mango");
        System.out.println("After addFirst: " + list);

        // addLast() - Add at end
        list.addLast("Orange");
        System.out.println("Peek => " + list.peek());   // Get First Element
        System.out.println("Pool => " + list.poll());   // Get First Element and then delete

        System.out.println("After addLast: " + list);

        // get() - Get element by index
        System.out.println("Element at index 2: " + list.get(2));

        // getFirst()
        System.out.println("First element: " + list.getFirst());


        // getLast()
        System.out.println("Last element: "  + list.getLast());


        // contains()
        System.out.println("Contains Banana: " + list.contains("Banana"));

        // set() - Update value
        list.set(1, "Grapes");
        System.out.println("After set: " + list);


        // remove() - Remove by object
        list.remove("Cherry");

        System.out.println("After remove Cherry: " + list);
        // removeFirst()
        list.removeFirst();

        System.out.println("After removeFirst: " + list);


        // removeLast()
        list.removeLast();

        System.out.println("After removeLast: " + list);

        System.out.println("Size: " + list.size());  // size()



        // Iterate LinkedList
        System.out.println("Elements:");

        for(String item : list) {
            System.out.println(item);
        }
        // clear()
        list.clear();

        System.out.println("After clear: " + list);



    }
}
