package oops.oopsbasics.constructor;

/**
 *
 * Constructor is a special type of method because
 *   - It has same name like a class.
 *   - No Return of the method
 *   - Moreover It get automatically called while we create an object of the class.
 *   - It means no need to call separately like a method
 *   - Constructors can be overloaded.
 *   - Constructor call another constructor with in a class, using this()
 *   - Constructor call the parent class constructor using super()
 *   - Constructors cannot be overridden like a method.(Constructors are not inherited by subclasses.)
 *
 * A constructor is a special member of a class that is automatically called when an object is created.
 * The primarily use of the constructor is to initialize the instance variable.
 *
 * Constructor is getting when object is creation is going on, JVM first allocates memory for the object
 * and then executes the constructors to initialize the instance variables.
 * By the time, Object creation is completed, the constructors execution is also completed.
 *
 *  Parameterized Constructor : It takes the value at the time of object creation that's why we get flexibility interns of values.
 *
 *
 */
public class ConstDemo
{
    String name;
    int age;
    ConstDemo()
    {
        name = "Raj";
        age = 30;
    }

    void display()
    {
        System.out.println("I am the method");
        System.out.println("Name is = " + name);
        System.out.println("Age is = " + age);
    }

    public static void main(String args[])
    {
        ConstDemo demo = new ConstDemo();
          demo.display();
    }


}
