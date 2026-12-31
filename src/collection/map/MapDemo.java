package java.collection.map;

import java.util.HashMap;
import java.util.Map;

/**
 * Map Method :
 *  public void put(Object key, Object value)
 *  public void get(Object key)
 *  public void remove(Object key)
 *  public void containsKey(Object key)
 *  public void containsValue(Object value)
 *  public Set keySet()
 *  public Set entrySet()
 *
 *  - A Set that is obtained by the entrySet() method contains the value of type Map.Entry
 *  - Entry is the nested interface of map implementation of this interface is provided by all map implementation.
 *  - Entry interface contains following methods :
 *   1. getKey() : returns the key
 *         public Object getKey()
 *
 *   2. getValue() : returns the value
 *         public Object getValue()
 *
 *
 *
 *
 *
 */

public class MapDemo
{
    public static void main(String[] args)
    {
        Map map = new HashMap<>();
        map.put("Alice", 25);
        map.put("Bob", 30);
        map.put("Charlie", 35);
        map.put(null, "12");
// Print out the values associated with each key
        System.out.println("Alice's age: " + map.get("Alice"));
        System.out.println("Bob's age: " + map.get("Bob"));
        System.out.println("Charlie's age: " + map.get("Charlie"));

// Print out all the keys in the map
        System.out.println("Keys: " + map.keySet());

// Print out all the values in the map
        System.out.println("Values: " + map.values());

// Print out all the key-value pairs in the map
        System.out.println("Entries: " + map.entrySet());

// Remove a key-value pair from the map
        map.remove("Charlie");

// Print out the updated key-value pairs in the map
        System.out.println("Entries (after removal): " + map.entrySet());
    }
}
