package oops.finalkeyword;

/**
 *  - Final keyword can be used before the class, before the method and before the variables.
 *  - Final class : We cannot inherit the final class, We can only create an object of it.
 *          final class Parent
 *          { }
 *          class Tester extends Parent     // not possible to extends
 *          {}
 *
 * - Final method : We cannot override the final method.
 *       class parent
 *       {
 *           public final void disp()
 *           {
 *
 *           }
 *       }
 *      class Tester extends Parent
 *       {
 *           public void disp()       // not override
 *           {
 *
 *           }
 *       }
 *
 * - Final variable : We cannot change the value of the final variable.
 *        final int var = 10;
 *             ++var;
 *        System.out.println(var); // not possible to modify the value
 *
 */


final class Parent
{
    final int var = 10;
    public final void disp()
    {
      //  ++var;
    }
}

public class Tester
{
}
