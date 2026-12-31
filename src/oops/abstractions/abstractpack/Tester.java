package oops.abstractions.abstractpack;

/**
 * We can not create an object of the abstract class because it is incomplete, So can we use the constructor in the abstract class?
 *  - Yes, We can have the constructors in the abstract class because of constructor chaining.
 *
 */

abstract class Parent
{
    Parent()
    {
        System.out.println("I am constructor");
    }
}

public class Tester extends Parent
{
    Tester()
    {
        super();
        System.out.println("Child constructor");
    }

    public static void main(String args [] )
    {
        Tester obj = new Tester();
    }
}
