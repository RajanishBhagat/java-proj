package oops.oopsbasics.statickeyword.staticpack;

/**
 *  static keyword is basically used to define the class and methods that belongs to class and not to a particular object of class.
 *  It means static keyword associated with the variables and methods with a class and not to be the object of the class.
 *  So use them no need to create an object of the class, It is optional.
 *
 *  Some Rules :
 *   Rule 1: Static methods can access only static members directly.
 *   Rule 2: Instance methods can access both static and instance members.
 *   Rule 3: this and super cannot be used inside a static method.
 *
 */
public class StaticDemo
{
    static String cname = "Google";

    static void disp()
    {
        System.out.println("Company Name is => " + cname);
    }

    // static block
    static {
        System.out.println("Static Block");
    }

    public static void main(String args[])
    {
        disp();
        StaticDemo.disp();

        StaticDemo sd = new StaticDemo(); // Optional
            sd.disp();
    }
}
