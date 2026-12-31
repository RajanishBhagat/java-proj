package oops.polymorphism.superkeyword;

/**
 * super() function to call parent constructor
 * super() must be the first statement in constructor.
 * java by default will automatically add in first line of constructor (it is not with this() function).
 *
 */
class Parent
{
    Parent()
    {
        System.out.println("I am parent class");
    }
}

class Child extends Parent
{
    Child()
    {
        super();   // If you not call, java by default will automatically add in first line of constructor
        System.out.println("I am child class");

    }
}


public class SuperConst
{
    public static void main(String args[])
    {
        Child c = new Child();

    }
}
