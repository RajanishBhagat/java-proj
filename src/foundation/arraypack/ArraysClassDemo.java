package foundation.arraypack;

import java.util.Arrays;
import java.util.List;

/**
 * The Arrays class is a utility class that contains static methods for manipulating arrays, including sorting, searching, comparing, copying, and converting arrays.
 *
 */
public class ArraysClassDemo
{
    public static void main(String[] args)
    {
        int[] arr = {5, 2, 8, 1, 9};
        // toString()
        System.out.println("Original : "  +Arrays.toString(arr));

        // sort()
        Arrays.sort(arr);
        System.out.println("Sorted : "  +Arrays.toString(arr));


        System.out.println("****Arrays.copyOf(array, array.length)***Arrays.copyOfRange(arr,0,arr.length)********");
        int[] a = {1,2,3};
        int[] b = Arrays.copyOf(a, a.length);
        System.out.println("Equals : "   + Arrays.equals(a, b));

        int[] array = {2, 3, 12, 4, 12, -2};
        int[] copy =  Arrays.copyOf(array, array.length);
        System.out.println("Copy : "   + Arrays.toString(copy));

        // copyOfRange()
        int[] destination1 = Arrays.copyOfRange(array, 0, array.length);
        System.out.println("destination1 = " + Arrays.toString(destination1));
        System.out.println("#########################################################");



        System.out.println("**********Arrays.equals(a,b)****Arrays.mismatch(a,b)********");
        int[] x = {1,2,3};
        int[] y = {1,2,5};
        System.out.println("Equals : " + Arrays.equals(x,y));
        System.out.println("Mismatch Index : "   + Arrays.mismatch(x, y));
        System.out.println("#########################################################");


        // fill()
        int[] arr2 = new int[5];
        Arrays.fill(arr2, 100);
        System.out.println("Filled : "   + Arrays.toString(arr2));

        // Convert to List
        String[] names = {"Raj", "Amit"};
        List<String> list = Arrays.asList(names);
        System.out.println(list);

        // Stream
        Arrays.stream(arr).forEach(System.out::println);

    }
}
