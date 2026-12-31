package java.collection.map;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo
{
    public static void main(String[] args)
    {
// Create a new HashMap
        HashMap<String,Integer> map = new HashMap<>();
// Add key-value pairs to the HashMap
        map.put("John", 25);
        map.put("Alice", 32);
        map.put("Bob", 27);
        map.put("Kate", 29);
// Get the value associated with a key
        int age = map.get("Alice");
        System.out.println("Alice's age is " + age);

        boolean isPresent = map.containsKey("Bob"); // Check if a key is present in the HashMap
        System.out.println("Is Bob present in the map? " + isPresent);

        map.remove("Kate"); // Remove a key-value pair from the HashMap

// Iterate using keySet()
        for(String key : map.keySet()) {

            System.out.println(key);
        }

// Iterate using values()
        for(Integer value : map.values()) {

            System.out.println(value);
        }

// Iterate over the keys in the HashMap
        for (String name : map.keySet())
        {
            System.out.println(name + " is " + map.get(name) + " years old");
        }

// BestWay
        for (Map.Entry<String, Integer> entry : map.entrySet()) {

            System.out.println(
                    entry.getKey() + " is " + entry.getValue() + " years old"
            );
        }



        // getOrDefault() - Get value if key exists else default value
        System.out.println("Age of John: " + map.getOrDefault("John", 0));

        // containsKey() - Check key exists
        System.out.println("Contains Bob: " + map.containsKey("Bob"));
        // containsValue() - Check value exists
        System.out.println("Contains age 40: " + map.containsValue(40));

        // putIfAbsent() - Add only if key does not exist ( suppose 1 key-value pair wanted to add at run time)
        map.putIfAbsent("Emily", 45);
        System.out.println("After putIfAbsent: " + map);

        // size() - Number of entries
        System.out.println("Size: " + map.size());

        // isEmpty() - Check empty
        System.out.println("Is Empty: " + map.isEmpty());

        // remove() - Remove key-value pair
        map.remove("David");
        System.out.println("After removing David: " + map);

        // replace() - Replace value of existing key
        map.replace("Alice", 28);
        System.out.println("After replacing Alice: " + map);

        // compute() - update value based on existing value
        map.compute("Alice",
                (key,value) -> value + 5);

        System.out.println("\nAfter compute: " + map);


        // merge() - combine/update values
        map.merge("Bob", 10, Integer::sum);

        System.out.println("After merge: " + map);


        // clear() - Remove all elements
        map.clear();

    }

}
