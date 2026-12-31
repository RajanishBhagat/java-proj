package oopsadvance.singletonpack;

/**
 * A Singleton Class in Java is a class that allows only one object (instance) to be created throughout the application
 * and provides a global way to access that instance.
 * It is a commonly used design pattern when exactly one shared object is needed.
 *
 * Common use cases:
 *      Database connection manager
 *      Configuration manager
 *.     Logger
 *      Cache manager
 *
 * Characteristics of a Singleton Class
 *      Constructor is private (prevents object creation using new).
 *      A private static instance holds the single object.
 *      A public static method returns that object.
 *
 * Interview Definition :
 * A Singleton class is a class that ensures only one instance of itself exists in the JVM and provides a global access point to that instance
 *
 * Difference Between Normal Class and Singleton Class
 *  Normal Class                      ||	Singleton Class
 *  Multiple objects can be created	       Only one object can be created
 *  Constructor is public	               Constructor is private
 *  Objects created using new	           Object obtained through getInstance()
 *  More memory usage	                   Less memory usage
 *
 * Why is the constructor of a Singleton class declared private?
 * Answer: To prevent other classes from creating multiple objects using the new keyword. Only the Singleton class itself can create and manage its single instance.
 *
 *
 */

class  Singleton
{
    // Single instance of the class
    private static Singleton instance ;

    // Private constructor
    private Singleton()
    {
    }

    // Global access method
    public static Singleton getInstance() {
        return instance;
    }
}


public class SingeltonMain
{
    public static void main(String[] args) {

        Singleton obj1 = Singleton.getInstance();
        Singleton obj2 = Singleton.getInstance();

        System.out.println(obj1 == obj2); // true
    }
}


