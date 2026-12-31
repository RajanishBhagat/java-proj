package oops.oopsbasics.statickeyword.iibsib;
/**
 * An Instance Initialization Block is a block of code enclosed in {} without the static keyword.
 * It executes every time an object is created, before the constructor.
 *
 * Executes every time an object is created.
 * Runs before the constructor.
 * Can access both instance and static members.
 * Multiple instance blocks are allowed.
 *
 */

class InitDemo
{
    {
        System.out.println("Instance Initialization Block");
    }

    InitDemo()
    {
        System.out.println("Constructor of InitBlock");
    }

    InitDemo(int x)
    {
        System.out.println("Constructor of InitBlock => " + x);
    }



}
public class IIBDemo
{
   public static void main(String args[])
   {
       InitDemo demo = new InitDemo();
       InitDemo demo1 = new InitDemo(101);
   }
}

// Output :
    //Instance Initialization Block
    //Constructor of InitBlock
    //Instance Initialization Block
    //Constructor of InitBlock => 101