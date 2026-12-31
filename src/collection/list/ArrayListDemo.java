package java.collection.list;

import java.util.ArrayList;
import java.util.List;

/**
 * ArrayList is a dynamic array implementation of the List interface in Java that maintains insertion order and allows duplicate elements.
 * It provides fast random access using indexes
 * but insertion and deletion in the middle are slower because elements need to be shifted."
 *
 * | Method             | Description           | Example                 |
 * | ------------------ | --------------------- | ----------------------- |
 * | `add()`            | Add element           | `list.add("Java")`      |
 * | `add(index,value)` | Add at position       | `list.add(1,"Java")`    |
 * | `get()`            | Get element           | `list.get(0)`           |
 * | `set()`            | Update element        | `list.set(0,"API")`     |
 * | `remove()`         | Remove element        | `list.remove("Java")`   |
 * | `contains()`       | Check element         | `list.contains("Java")` |
 * | `size()`           | Number of elements    | `list.size()`           |
 * | `isEmpty()`        | Check empty           | `list.isEmpty()`        |
 * | `indexOf()`        | Find index            | `list.indexOf("Java")`  |
 * | `lastIndexOf()`    | Last occurrence index | `list.lastIndexOf()`    |
 * | `clear()`          | Remove all            | `list.clear()`          |
 * | `toArray()`        | Convert to array      | `list.toArray()`        |
 * | `iterator()`       | Iterate elements      | `list.iterator()`       |
 *
 */


public class ArrayListDemo
{
    public static void main(String args[])
    {
        List myList = new ArrayList();
        myList.add('a');
        myList.add("apple");
        myList.add("banana");
        myList.add("orange");
        myList.add(12345);
        myList.add(35.5);
        myList.add(true);
        myList.add(2,"raj");



        System.out.println("Size => " + myList.size());
        System.out.println(myList);  // Output : [apple, banana, orange, 12345, 35.5, true, a]

        //Best way to print

        for(int i=0 ; i<myList.size();i++)
        {
            System.out.println(myList.get(i));
        }

        for (Object s : myList)
        {
            System.out.println(s);
        }


        System.out.println("The first fruit is " +  myList.get(0)); // first index's value

        myList.remove("banana");
        myList.remove(0);

        myList.set(2,"soma");  // used to update the element
        System.out.println(myList);

        // indexOf()
        System.out.println("Index of Banana: " + myList.indexOf("Banana"));

        // isEmpty() - Check empty
        System.out.println("Is Empty: " + myList.isEmpty());

        // toArray() => It is used to convert a java.collection (like ArrayList, LinkedList, HashSet, etc.) into an array.
        Object[] array = myList.toArray();
        // Print array values
        for(Object value : array) {

            System.out.println(value);
        }

        //clone()

        // Clone ArrayList

        ArrayList<String> list1 = new ArrayList<>();

        list1.add("Apple");
        list1.add("Banana");
        list1.add("Cherry");

        ArrayList<String> list2 = (ArrayList<String>) list1.clone();
        System.out.println("Original List: " + list1);

        System.out.println("Cloned List: " + list2);
        // Modify cloned list
        list2.add("Mango");
        System.out.println("After modifying clone:");
        System.out.println("Original List: " + list1);
        System.out.println("Cloned List: " + list2);


    // containsAll() : containsAll() method is used to check whether one java.collection contains all elements of another java.collection.

        System.out.println("List 1 => " + list1);   // [Apple, Banana, Cherry]
        System.out.println("List 2 => " + list2);  // [Apple, Banana, Cherry, Mango]

        System.out.println("Contains All => " + list2.containsAll(list1));

        System.out.println("Retain All => " + list2.retainAll(list1));
    }
}
