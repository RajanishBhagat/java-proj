package java.collection.set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class LinkesHashSetDemo
{
    public static void main(String[] args) {

        // Create HashSet
      //  Set<String> set = new HashSet<>();
        Set set = new LinkedHashSet<>();
        set.add('a');
        set.add("apple");
        set.add("banana");
        set.add("orange");
        set.add(12345);
        set.add(35.5);
        set.add(true);
        set.add("Apple");   // duplicate value

        // LinkedHashSet means  insertion order
        System.out.println("HashSet: " + set);   // Print HashSet

        System.out.println("Size: " + set.size());   // size() - count elements

        System.out.println("Contains Banana: " + set.contains("Banana"));  // contains() - check element exists

        set.remove("Cherry");   // remove() - remove element
        System.out.println("After removing Cherry: " + set);

        System.out.println("Is Empty: "  + set.isEmpty());    // isEmpty()

        // Iterate HashSet
        System.out.println("Elements:");

        for(Object value : set) {
            System.out.println(value);
        }

        // Add all elements from another java.collection
        Set<String> newSet = new HashSet<>();
        newSet.add("Mango");
        newSet.add("Orange");

        set.addAll(newSet);

        System.out.println("After addAll: " + set);

        // Check common elements
        System.out.println(
                "Contains all Mango and Orange: "
                        + set.containsAll(newSet)
        );


        // Remove all elements of another java.collection
        set.removeAll(newSet);
        System.out.println("After removeAll: " + set);

        set.clear();   // Clear all elements

        System.out.println("After clear: " + set);
    }
}

