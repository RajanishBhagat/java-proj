package collection.comprableandcomprator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
    - Comparator is used to define custom sorting orders for objects.
        - It belongs to the java.util package.
        - It contains the compare() method.
        - Sorting logic is implemented in a separate class or using a lambda expression.
        - It supports multiple sorting orders.

     - Syntax:
           public interface Comparator<T> {
                int compare(T obj1, T obj2);
            }

     - Difference between Comparable and Comparator
        Comparable	                            Comparator
        Used for natural sorting.           	Used for custom sorting.
        Belongs to java.lang.	                Belongs to java.util.
        Uses compareTo().	                    Uses compare().
        Implemented inside the same class.	    Implemented separately or using lambda.
        Provides one natural sorting order.	    Supports multiple sorting orders.
        Example: Sort by Employee ID.	        Example: Sort by Name, Salary, Age.

      - Important: Return values of compareTo() and compare(), Both methods return an integer.

        Return value	    Meaning
        Negative	        First object is smaller than second object.
        Zero	            Both objects are equal for comparison.
        Positive	        First object is greater than second object.

       For Example :
            return e1.id - e2.id;  // Ascending order
            return e2.id - e1.id;  // Descending order

      - Remember this simple concept:
            - Comparable = Compare objects within the same class (compareTo()).
            - Comparator = Compare objects using an external sorting strategy (compare()).

*/

/**
 * The objective of below program is to sort Employee objects alphabetically based on their names using Comparator.
 * Let's understand this program line by line, especially how Comparator, Collections.sort() and the Lambda Expression work together.
 * Comparision Code :
      Collections.sort(employees,  (e1, e2) -> e1.name.compareTo(e2.name));

      Syntax is : Collections.sort(employees, comparator);

       -  (e1, e2)  : This is a Java Lambda Expression => In simple words, Java passes two Employee objects for comparison.
       -  e1.name.compareTo(e2.name)  :  Comparison criteria => compareTo() is the String class's method. It is not the compareTo() method that we implemented in our Employee class in the previous example.

 * How does Comparator work internally?
    Lambda Expression:   (e1, e2) -> e1.name.compareTo(e2.name)
    Is equivalent to writing an anonymous Comparator implementation:

        Collections.sort(employees, new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {

            return e1.name.compareTo(e2.name);
            }
        });

 * How to sort using different criteria with Comparator?
 * Sort by Employee ID
         Collections.sort(employees,
         (e1, e2) -> Integer.compare(e1.id, e2.id));
 * Sort by Employee Name
         Collections.sort(employees,
         (e1, e2) -> e1.name.compareTo(e2.name));
 * Sort by Employee ID in descending order
         Collections.sort(employees,
         (e1, e2) -> Integer.compare(e2.id, e1.id));
 *
 * Comparable vs Comparator: Final understanding
         Comparable	                                            Comparator
         Interface implemented inside the Employee class.	    Separate sorting strategy.
         Uses compareTo().	                                    Uses compare().
         Defines natural sorting order.	                        Defines custom sorting order.
         Collections.sort(employees)	                        Collections.sort(employees, comparator)
         Generally one natural sorting order.	                Multiple sorting criteria possible.
 *
 */

class Employee
{

    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }


}

public class ComparatorDemo
{
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(103, "Rahul"));
        employees.add(new Employee(101, "Amit"));
        employees.add(new Employee(102, "John"));

        // Sort employees by name
        Collections.sort(employees,
                (e1, e2) -> e1.name.compareTo(e2.name));

        for (Employee e : employees) {
            System.out.println(e.id + " " + e.name);
        }
    }

}
