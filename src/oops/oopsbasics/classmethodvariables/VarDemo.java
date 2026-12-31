package oops.oopsbasics.classmethodvariables;

/**
 * A variable is a named memory location used to store data.
 * The value stored in a variable can change during program execution (unless it is declared final).
 * Type of java variable :
 *   1. instance variable : An instance variable is declared inside a class but outside methods, constructors, and blocks.
 *.
 *   2. local variable : A local variable is declared inside a method, constructor, or block.
 *
 *   3. Static Variable (Class Variable) : A static variable is declared using the static keyword.
 *
 */
public class VarDemo
{
    // instance variable
     String name = "Raj";
     int age = 35;

     void show()
     {
         // local variable
         // String name = "Raj";
         // int age = 35;
         System.out.println( name);
         System.out.println(age);
     }

     void display()
     {
         System.out.println("Name is = " + name);
         System.out.println("Age is = " + age);
     }

     public static void main(String args[])
     {
         VarDemo demo = new VarDemo();
            demo.show();
            demo.display();
     }

}
