package java.collection.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

/**
 *  Iterator is an interface.
 *  Implementation of this interface is provided by the all java.collection in their own way.
 *
 *  public Iterator iterator() => is used to obtain the Iterator for traversing the elements.
 *
 *  hasNext() :  public boolean hasNext()
 *     It return true if there is an element to be traversed.
 *
 *  next() : public Object next()
 *     This method does two task :
 *       1. It returns the current element
 *       2. It moved the cursor on the next element
 *
 *  remove() : It is used to remove the last traversed element from the java.collection.
 *
 *  ListIterator is an interface.
 *  public ListIterator listIterator()
 *  - ListIterator has the extension of the iterator that support the bidirectional traversal.
 *  - ListIterator provides some additonal methods :
 *    1. hasPrevious()  - It returns true, if there is an element for traversing
 *       public boolean hasPrevious()
 *
 *    2. previous() -
 *       This method does two task :
 *         1. It returns the current element
 *         2. It moved the cursor on the previous element
 *       public boolean previous()
 *
 *
 *
 *
 */
public class IteratorUse
{
    public static void main(String args[])
    {
        ArrayList list = new ArrayList();
           list.add("Raj");
           list.add(1,"DD");
           list.add("Max");
           list.add("Som");
           list.add(2,"Nitin");

    // Use of iterator
         Iterator itr = list.iterator();

        while (itr.hasNext())
        {
            System.out.println(itr.next());
        }


      // Use of ListIterator
        ListIterator litr = list.listIterator();

        System.out.println("Elements of list in the order of insertion");
        while (litr.hasNext())
        {
            System.out.println(litr.next());
        }

        System.out.println("Elements of list in reverse order");
        while (litr.hasPrevious())
        {
            System.out.println(litr.previous());
        }
    }
}
