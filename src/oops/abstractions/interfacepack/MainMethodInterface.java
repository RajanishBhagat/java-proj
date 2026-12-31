package oops.abstractions.interfacepack;

/**
 * Main Method in interface is possible because jvm needs only static and main method.
 * and after java 8 static method is allowed in interface.
 *
 */

public interface MainMethodInterface
{
    public static void main(String args[])
    {
        System.out.println("Hello World");
    }
}
