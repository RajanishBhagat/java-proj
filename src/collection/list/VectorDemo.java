package java.collection.list;

import java.util.Vector;

/**
 * Vector is a synchronized dynamic array implementation of the List interface in Java that maintains insertion order,
 * allows duplicate elements, and provides fast random access using indexes.It is  thread-safe because its methods are synchronized.
 *
 * Where to use ? => Multi-threaded applications=> When multiple threads add/remove data from the same java.collection.
 *
 * Real-world example ? => Imagine a banking system:
 *      Thread 1 -> Add transactions
 *      Thread 2 -> Read transactions
 *      Thread 3 -> Remove old transactions
 *      Vector<Transaction> transactions = new Vector<>(); // Vector protects the java.collection from simultaneous modification issues.
 *
 *
 * Vector Methods :
 *
 *   add(element)
 *   add(index, element)
 *   get(index)
 *   remove(index)
 *   remove(element)
 *   set(index, element)
 *   size()
 *   capacity()
 *   addElement(element)
 *   removeElement(element)
 *   firstElement()
 *   lastElement()
 *
 */
public class VectorDemo {
    public static void main(String[] args) {
        Vector<String> vector = new Vector<>();
        vector.add("Apple");
        vector.add("Banana");
        vector.add("Cherry");

        System.out.println("Vector: " + vector);

        // add(index, element)
        vector.add(1, "Mango");

        System.out.println("After adding Mango: " + vector);

        // get() - Get element by index
        System.out.println("Element at index 2: " + vector.get(2));

        // firstElement()
        System.out.println("First element: " + vector.firstElement());

        // lastElement()
        System.out.println("Last element: " + vector.lastElement());

        // contains()
        System.out.println("Contains Banana: " + vector.contains("Banana"));

        // set() - Replace element
        vector.set(0, "Orange");

        System.out.println("After replace: " + vector);

        vector.remove("Cherry");  // remove()

        System.out.println("After removing Cherry: " + vector);

        // remove(index)
        vector.remove(1);

        System.out.println("After removing index 1: " + vector);

        // size()
        System.out.println("Size: " + vector.size());

        // capacity()
        System.out.println("Capacity: " + vector.capacity());

        System.out.println("Last Element => " + vector.get(vector.size()-1));
        // Iterate Vector
        System.out.println("Elements:");

        for (String value : vector) {
            System.out.println(value);
        }



        vector.clear();  // clear()
        System.out.println("After clear: " + vector);
    }
}
