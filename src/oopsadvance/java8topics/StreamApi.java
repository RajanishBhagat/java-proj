package oopsadvance.java8topics;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/**
 * Stream API is a feature introduced in Java 8 that provides a functional approach to processing collections of data.
 *
 * The Stream API in Java helps process collections of data with less code using operations
 * like filtering, mapping, and reducing, supports sequential and parallel execution, and does not modify the original data source by default.
 *
 *  Stream Pipeline :
                 Data Source
                 ↓
                 Intermediate Operations
                 ↓
                 Terminal Operation
                 ↓
                 Result
         // Data Source will never impact.
 *
 * Before Java 8
             List<String> names =  Arrays.asList("Raj", "Amit", "Rahul");

             for(String s : names) {
             if(s.startsWith("R")) {
             System.out.println(s);
             }
             }

 Using Stream API
             names.stream()
             .filter(s -> s.startsWith("R"))
             .forEach(System.out::println);

 * Note : streams are single-use. means
         Stream<String> str =  names.stream()
         .filter(s -> s.startsWith("R"))
         .map(s -> s.toUpperCase());     // Or     .map(String::toUpperCase)
         str.forEach(System.out::println);
         str.forEach(System.out::println); // It will give the error : java.lang.IllegalStateException: stream has already been operated upon or closed
 */
public class StreamApi
{
    public static void main(String args[])
    {
        List<String> names =  Arrays.asList("Raj", "Amit", "Rahul");
        names.stream()
                .filter(s -> s.startsWith("R"))
                .forEach(System.out::println);

        System.out.println("Use of filter() method ");
        // filter() : Returns elements matching a condition.
        List<Integer> list =  Arrays.asList(1,2,3,3);
        list.stream()
                .filter(x -> x % 2 == 0)
                .forEach(System.out::println);

        System.out.println("Use of map()  method ");
        // map() : Transforms data.
        list.stream()
                .map(x -> x * x)
                .forEach(System.out::println);

        System.out.println("Use of sorted()  method ");

        /*
        elements.stream()
                .map(WebElement::getText)
                .forEach(System.out::println);

         */

        // sorted()
        list.stream()
                .sorted()
                .forEach(System.out::println);


        System.out.println("Use of distinct()  method ");
        // distinct() => Removes duplicates.
        Stream<Integer> i =  list.stream()
                .distinct();
        i.forEach(System.out::println);



    }
}
