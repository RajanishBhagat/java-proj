package collection.generic;

import java.util.*;

/**
 * Generics is basically used for type safe java.collection.
 * In Java, <> is called the Diamond Operator. It was introduced in Java 7 to simplify the creation of objects using Generics.
 * Generics in Java are a feature that enables classes, interfaces, and methods to operate on different types
 * while providing compile-time type safety and eliminating explicit type casting.
 * 
 * Advantages of Generics :
 *   - Type Safety
 *   - Type Casting is not reuired
 *   - Compile Time checking
 *
 * Collection Generics Examples :
 *
 *    List<String> list =
 *         new ArrayList<>();
 *
 *    Set<Integer> set =
 *         new HashSet<>();
 *
 *    Queue<Customer> queue =
 *         new LinkedList<>();
 *
 *    Map<Integer,String> map =
 *         new HashMap<>();
 *
 *  Why does Collection use Generics?
 *          Because Generics provide:
                     Compile-time type safety
                     Elimination of explicit type casting
                     Better readability
                     Reusable code

 *  Real-Time Examples :
                 List<WebElement> elements;

                 Map<String, Integer> counts;

                 List<CustomerDTO> customers;

                 ResponseEntity<UserDTO>
 *
 */
public class GenericDemo
{
     public static void main(String args[])
     {
         Map<Integer,String> map =   new HashMap<>();
         map.put(1,"Raj");
         map.put(2,"Amit");

         List<String> names = new ArrayList<>();
         names.add("Raj");
         names.add("Amit");

         for(String s : names)
         {
             System.out.println(s);
         }

         Set<Integer> set = new HashSet<>();
         set.add(10);
         set.add(20);

     }
}
