package oops.oopsbasics.statickeyword.iibsib;

/**
 * A Static Initialization Block is a block declared with the static keyword.
 * It executes only once, when the class is loaded into memory.
 * Executes only once per class loading.
 * Runs before main() and before any object is created.
 * Used for initializing static variables or performing one-time setup.
 * Cannot directly access instance variables or methods.
 *
 */

class StaticBlockDemo
{
    static
    {
        System.out.println("Static Initialization Block");
    }

    StaticBlockDemo()
    {
        System.out.println("I am the Constructor");
    }

}

public class SIBDemo
{
    public static void main(String args[])
    {
        StaticBlockDemo sbd = new StaticBlockDemo();
    }
}



// Output
//    Static Initialization Block
//    I am the Constructor