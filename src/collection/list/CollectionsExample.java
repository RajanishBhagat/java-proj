package java.collection.list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsExample
{
    public static void main(String[] args)
    {
        List stringList = new ArrayList<>();
        stringList.add("apple");
        stringList.add("banana");
        stringList.add("cherry");

    // Print out the list
        System.out.println("Original list: " + stringList);  // Output : Original list: [apple, banana, cherry]

    // Sort the list using Collections.sort
        Collections.sort(stringList);
        System.out.println("Sorted list: " + stringList); // Sorted list: [apple, banana, cherry]


    // Reverse the list using Collections.reverse
        Collections.reverse(stringList);
        System.out.println("Reversed list: " + stringList); // Reversed list: [cherry, banana, apple]


    // Best Way to print

        for(int i=0 ; i<stringList.size();i++)
        {
            System.out.println(stringList.get(i));
        }

        for (Object s : stringList)
        {
            System.out.println(s);
        }


    }

}
