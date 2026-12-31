package oopsadvance.java8topics;

import java.util.Arrays;
import java.util.List;

/**
 * Parallel Stream is a Java 8 feature that allows stream operations to execute using multiple threads simultaneously, improving performance for large datasets.
 * A Parallel Stream divides data into multiple parts and processes them concurrently using the ForkJoinPool.

   Sequential Stream :
         List<Integer> list = Arrays.asList(1,2,3,4,5);

         list.stream()
         .forEach(System.out::println);

   Parallel Stream :
         list.parallelStream()
         .forEach(System.out::println);

          Or

         list.stream()
         .parallel()
         .forEach(System.out::println);

 * Order is Not Guaranteed
 *
 */
public class ParallelStream {
    public static void main(String[] args)
    {
        /*
        List<Integer> list =  Arrays.asList(1,2,3,4,5);

        list.parallelStream()
                .map(n -> n * n)
                .forEach(System.out::println);
        */

        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8);

        // Will execute sequentially
        numbers.parallelStream().forEach(num -> System.out.println( num + " -> " + Thread.currentThread().getName()));

        // Will execute parallely
        numbers.parallelStream()
                .forEach(num -> System.out.println( num + " -> " + Thread.currentThread().getName()));


    }
}