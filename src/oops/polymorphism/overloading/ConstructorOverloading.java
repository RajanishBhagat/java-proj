package oops.polymorphism.overloading;

/**
 * this() :  this() is used to call another constructor of the same class. This is called constructor chaining.
 * It helps avoid code duplication by reusing constructor logic.
 * this() must be the first statement inside a constructor.
 *
 * Memory Trick
 *    this → Current Object/refer instance variables
 *    this() → Current Class Constructor
 *
 *
 *    super → Parent Object
 *    super() → Parent Class Constructor
 *
 * Constructor Overloading : A class can have the multiple constructor with the different signature.
 *
 */


class ConstOverload {

    ConstOverload() {
        System.out.println("Default Constructor");
    }

    ConstOverload(int id) {
       this();            // Calls ConstOverload()
        System.out.println("Parameterized Constructor and id = " + id);

    }

    ConstOverload(int id, String name) {
       this(id);            // Calls ConstOverload(int id) -> Parameterized Constructor
        System.out.println("Parameterized Constructor and name = " + name);
    }


}

public class ConstructorOverloading
{
    public static void main(String args[])
    {
            new ConstOverload();
            new ConstOverload(100);
            new ConstOverload(101,"Raj");

    }
}
