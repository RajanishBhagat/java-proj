package java.collection.set;

import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {

        // Create TreeSet
        TreeSet<Integer> set = new TreeSet<>();

        set.add(50);
        set.add(20);
        set.add(40);
        set.add(10);
        set.add(30);
        set.add(20);   // Duplicate value

        System.out.println("TreeSet: " + set);

        // first() - smallest element
        System.out.println("First element: " + set.first());

        // last() - largest element
        System.out.println("Last element: " + set.last());

        // higher() - greater than given value
        System.out.println("Higher than 30: "  + set.higher(30));

        // lower() - smaller than given value
        System.out.println("Lower than 30: " + set.lower(30));

        // ceiling() - greater than or equal
        System.out.println("Ceiling of 35: " + set.ceiling(35));  // Ceiling of 35: 40

        // floor() - smaller than or equal
        System.out.println("Floor of 35: " + set.floor(35));   // Floor of 35: 30

        // contains()
        System.out.println("Contains 40: " + set.contains(40));

        System.out.println("Size: " + set.size());  // size()

        set.remove(20); // remove()

        System.out.println("After removing 20: " + set);


        // Iterate
        System.out.println("Elements:");

        for (Integer value : set) {
            System.out.println(value);
        }
        // pollFirst() - remove first element
        System.out.println("Removed first: "
                + set.pollFirst());


        // pollLast() - remove last element
        System.out.println("Removed last: " + set.pollLast());

        System.out.println("Final TreeSet: " + set);

        set.clear();  // clear()
        System.out.println("After clear: " + set);
    }
}
