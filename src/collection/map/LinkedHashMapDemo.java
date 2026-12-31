package java.collection.map;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * LinkedHashMap is a class that implements the Map interface.
 * It stores data in key-value pairs like HashMap, but it maintains the insertion order of elements.
 *
 *
 * Insertion order means the order in which elements are added (inserted) into a java.collection is maintained when we retrieve or print the elements.
 */
public class LinkedHashMapDemo
{
    public static void main(String[] args) {

        // Create LinkedHashMap
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();

        // Add key-value pairs
        map.put("John", 25);
        map.put("Alice", 32);
        map.put("Bob", 27);
        map.put("Kate", 29);

        // Print LinkedHashMap
        System.out.println("LinkedHashMap: " + map);

        // Get value using key
        System.out.println("Alice age: " + map.get("Alice"));

        // Check key exists
        System.out.println("Contains John: "
                + map.containsKey("John"));

        // Check value exists
        System.out.println("Contains age 27: "
                + map.containsValue(27));

        // Remove key-value pair
        map.remove("Kate");
        System.out.println("After removing Kate: " + map);


        // Replace value
        map.replace("John", 30);
        System.out.println("After replacing John: " + map);

        // Iterate using entrySet()
        System.out.println("Entries:");

        for(Map.Entry<String,Integer> entry : map.entrySet()) {
            System.out.println(
                    entry.getKey() + " = " + entry.getValue()
            );
        }

        System.out.println("Size: " + map.size());           // Size

        System.out.println("Is Empty: " + map.isEmpty());    // Check empty

        map.clear();   // Clear all data

        System.out.println("After clear: " + map);
    }
}
