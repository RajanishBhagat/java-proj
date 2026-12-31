package collection.comprableandcomprator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/**
 * - In Java, Comparable and Comparator are interfaces used to sort objects.
 *   Both help define how objects should be compared, but they differ in where and how the sorting logic is implemented.
 *
 * - Comparable Interface
 *       Comparable is used to define the natural sorting order of objects.
 *       - It belongs to the java.lang package.
 *       - It contains the compareTo() method.
 *       - Sorting logic is implemented inside the class whose objects need to be sorted.
 *       - It supports only one default/natural sorting order.
 *
 * Syntax:
 *          public interface Comparable<T> {
 *              int compareTo(T obj);
 *          }
 *
 *  - Comparable is used to define the natural sorting order of objects by implementing the compareTo() method inside the class.
 *
 *  - What does compareTo() return?  =>   The compareTo() method returns an integer value.

          Return    value	 Meaning	                                                 Sorting decision
          Negative   (-1)	Current object is smaller	                            Current object comes first
          Zero       (0)	Both objects are equal based on the comparison field	No ordering preference
          Positive   (+1)	Current object is greater	                            Other object comes first

 *

 */

/**
 * During sorting with comparable interface we also use Collection.sort() method then what is the role of compareTo() method of Comparable.
   - Collections.sort() performs the sorting operation. But the question is: How does Collections.sort() know whether to sort Employee objects by ID, Name, or Salary?
   - This is where the Comparable interface plays its role.
   - Understand the role of both
          Collections.sort() is the person performing the sorting.
          Comparable provides the sorting rules.
          compareTo() tells the sorting mechanism which object should come first.
   - Suppose we remove Comparable from the Employee class.
      We will receive the Compilation error, Because Java doesn't know how to compare two Employee objects.
   - Comparable solves this problem while implements Comparable<Employee>
        We are telling Java: "I want my Employee objects to be comparable with other Employee objects."
   - And here:
         public int compareTo(Employee e)       => We are defining the method that Java can use to compare two Employee objects.

   - Collections.sort() does the actual sorting, whereas Comparable defines the natural ordering logic that Collections.sort() uses to compare objects.
     That is the actual relationship between Collections.sort() and the Comparable interface.

 *
 */

/*
class Employee implements Comparable<Employee>
{

    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int compareTo(Employee e) {
        return this.id - e.id;
    }
}

public class ComparableDemo
{
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(103, "Rahul"));
        employees.add(new Employee(101, "Amit"));
        employees.add(new Employee(102, "John"));

        Collections.sort(employees);

        for (Employee e : employees) {
            System.out.println(e.id + " " + e.name);
        }
    }

}

*/


/*
 Output:
    101 Amit
    102 John
    103 Rahul

Here, compareTo() defines the natural sorting order based on Employee ID.
 */

/*
Explanation:
    - class is a keyword used to create a class.
    - Employee is the name of our class.
    - implements is used when a class wants to implement an interface.
    - Comparable is a predefined Java interface.
    - Employee inside Comparable<Employee> specifies that we want to compare Employee objects with other Employee objects

    Why do we implement Comparable?
        Because we want to define how Employee objects should be sorted.
        For example:
            - Sort employees by ID.
            - Sort employees in ascending order of ID.
    We define this sorting logic using the compareTo() method.

Override compareTo() method :
    - This is the most important part of the Comparable interface.
    @Override
    public int compareTo(Employee e) {
        return this.id - e.id;
    }

    - @Override is an annotation.
    - It indicates that we are overriding a method inherited from an interface or parent class.
    - Here, we are implementing the compareTo() method declared in the Comparable interface.

        Let's break it down:
        Keyword         	Meaning
        public	            Method can be accessed from other classes.
        int	Method          returns an integer value.
        compareTo	        Method name defined in Comparable.
        Employee e	        Accepts another Employee object for comparison.

     - What is Employee e?
       It represents the second Employee object that will be compared with the current Employee object.

return this.id - e.id;
   This statement defines our sorting logic.
    - this.id represents the ID of the current Employee object.
    - e.id represents the ID of another Employee object.
    - We subtract the second employee's ID from the current employee's ID.
    Let's understand with an example.

    Employee e1 = new Employee(103, "Rahul");
    Employee e2 = new Employee(101, "Amit");

    If the comparison is:    this.id - e.id   => 103 - 101 = 2
    (The result is positive, This means the first object is greater than the second object.)

    Important comparison rules:
        Expression	    Result	    Meaning
        101 - 103	    -2	        First object is smaller.
        101 - 101	     0	        Both IDs are equal.
        103 - 101	     2	        First object is greater.

     Because we subtract the second ID from the first ID, the sorting order will be ascending.

Explanation of class ComparableDemo

 - Add Employee objects to the list
        employees.add(new Employee(103, "Rahul"));
        employees.add(new Employee(101, "Amit"));
        employees.add(new Employee(102, "John"));

 - Before sorting, our ArrayList looks like this:
        Employee list before sorting
        Index	ID	    Name
          0 	103	    Rahul
          1	    101	    Amit
          2	    102	    John

  - Sort the Employee objects  :   Collections.sort(employees);
    But how does Java know which field to sort?
    This is where Comparable comes into the picture.
    Because the Employee class implements Comparable<Employee>, Java automatically uses the overridden compareTo() method to compare Employee objects.

    Our sorting logic is:
        return this.id - e.id;
     Therefore, Java sorts the Employee objects based on their IDs in ascending order.

     After sorting:

     Employee list after sorting
        Index	    ID	    Name
        0	        101	    Amit
        1	        102	    John
        2	        103	    Rahul

  Complete program execution flow
         1. Create Employee class
                Declare id and name variables
         2. Implement Comparable
                Define compareTo() method
         3. Create Employee objects
                103 Rahul, 101 Amit, 102 John
         4. Add objects to ArrayList
         5. Collections.sort(employees)
                Uses compareTo() to compare Employee IDs
         6. Print sorted Employee objects
                101 Amit → 102 John → 103 Rahul


 */