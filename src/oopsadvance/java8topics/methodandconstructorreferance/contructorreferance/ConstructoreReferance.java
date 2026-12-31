package oopsadvance.java8topics.methodandconstructorreferance.contructorreferance;

/**
 * Constructor Reference is a way to refer to a constructor without invoking it directly.
 * Constructor references use the ::new syntax and are primarily used with functional interfaces.
 * A constructor reference is a shorter form of a lambda expression that creates an object.
 * Constructor Reference :  Class name :: new
 *      If the functional interface method return an object, We should go for constructor reference.
 *
 */


interface Z
{
    Something get();

}
class Something
{
    Something()
    {
        System.out.println("Constructor Called !!");
    }
}

public class ConstructoreReferance
{
   public static  void main(String args[])
   {
        Z z = Something::new;
         z.get();
   }
}
