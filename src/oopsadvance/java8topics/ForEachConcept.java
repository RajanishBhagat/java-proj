package oopsadvance.java8topics;

import java.util.Arrays;
import java.util.List;

/**
 *
 *  Before java 8 :
             List<String> names =  Arrays.asList("Raj", "Amit", "Rahul");

             for(String name : names) {
             System.out.println(name);
             }
 *  With java 8 :
                 List<String> names = Arrays.asList("Raj", "Amit", "Rahul");
                 names.forEach(name ->  System.out.println(name));

         Or using Method Reference:
                 names.forEach(System.out::println);

 *
 * How it Works Internally
      forEach() accepts a Consumer<T> interface that have accept(T t) method. (T belongs to Type means Integer, String)
 *
 *
 */
public class ForEachConcept
{
    public static void main(String args[])
    {
        List<String> names =  Arrays.asList("Raj", "Amit", "Rahul");

           names.forEach(name -> System.out.println(name));

        // names.forEach(System.out::println);


    }
}
