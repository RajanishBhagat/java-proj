package java.collection.map;
import java.util.TreeMap;
import java.util.Map;

public class TreeMapDemo {
    public static void main(String[] args) {

        TreeMap<String, Integer> treeMap = new TreeMap<>();

        // add elements (put)
        treeMap.put("Alice", 25);
        treeMap.put("Bob", 30);
        treeMap.put("Charlie", 35);
        treeMap.put("David", 40);
        treeMap.put("Emily", 45);

        // Print TreeMap
        System.out.println("TreeMap: " + treeMap);

        // get() - get value using key
        System.out.println("Age of Charlie: " + treeMap.get("Charlie"));

        // containsKey() - check key exists
        System.out.println("Contains Bob: " + treeMap.containsKey("Bob"));

        // containsValue() - check value exists
        System.out.println("Contains age 40: " + treeMap.containsValue(40));

        // firstKey() - get first key
        System.out.println("First Key: " + treeMap.firstKey());

        // lastKey() - get last key
        System.out.println("Last Key: " + treeMap.lastKey());


        // higherKey() - key greater than given key
        System.out.println("Higher key than Bob: " + treeMap.higherKey("Bob")); // Higher key than Bob: Charlie


        // lowerKey() - key smaller than given key
        System.out.println("Lower key than Charlie: " + treeMap.lowerKey("Charlie")); // Lower key than Charlie: Bob


        // ceilingKey() - key >= given key (Greater or equal key)
        System.out.println("Ceiling key of Bob: " + treeMap.ceilingKey("Bob")); // Ceiling key of Bob: Bob

        // floorKey() - key <= given key (Smaller or equal key)
        System.out.println("Floor key of Bob: " + treeMap.floorKey("Bob"));  // Floor key of Bob: Bob

        // size()
        System.out.println("Size: " + treeMap.size());

        // isEmpty()
        System.out.println("Is Empty: " + treeMap.isEmpty());

        // remove()
        treeMap.remove("David");
        System.out.println("After removing David: " + treeMap);

        // replace()
        treeMap.replace("Alice", 28);
        System.out.println("After replacing Alice age: " + treeMap);

        // Iterate keys
        System.out.println("Keys:");
        for(String key : treeMap.keySet()) {
            System.out.println(key);
        }

        // Iterate values
        System.out.println("Values:");
        for(Integer value : treeMap.values()) {
            System.out.println(value);
        }

        // Iterate key-value pair
        System.out.println("Entries:");
        for(Map.Entry<String,Integer> entry : treeMap.entrySet()) {

            System.out.println(
                    entry.getKey() + " = " + entry.getValue()
            );
        }

        // firstEntry()
        System.out.println("First Entry: " + treeMap.firstEntry());

        // lastEntry()
        System.out.println("Last Entry: " + treeMap.lastEntry());

        // pollFirstEntry() - remove first entry
        System.out.println("Removed First Entry: "
                + treeMap.pollFirstEntry());

        // pollLastEntry() - remove last entry
        System.out.println("Removed Last Entry: "
                + treeMap.pollLastEntry());

        treeMap.clear();    // clear()
        System.out.println("After clear: " + treeMap);
    }
}