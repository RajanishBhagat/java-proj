package oops.accessspecifier.onepack;

/**
 *  private things can be call with in a class only
 *  private member belongs only to its own class and cannot be accessed or overridden by subclasses.
 *  private restricts access to members, not to object
 */
class PDemo
{
    private String name = "Raj";

    private void disp()
    {
        System.out.println("Name is => " + name);
    }
}

class CDemo
{
    private int age = 35;

    private CDemo()
    {

    }
    private void show()
    {
        System.out.println("Age  => " + age);
    }
}
public class PrivateDemo
{
    public static void main(String args[])
    {
        PDemo pDemo = new PDemo();

        // We can not call private members from other class, but We can create an object
       // System.out.println("Name is = " + pDemo.name);
       //  pDemo.disp();

        // We will be even not able to create an object if constructor will be private
       // CDemo cDemo = new CDemo();
    }
}
