package oopsadvance.java8topics.methodandconstructorreferance.methodreferance;

import java.util.Comparator;

/**
 * Method Reference is the way to refer to a method without invoking it.
         Dog dog = new Dog();     // dog is the object reference
             dog.bark();  // here bark method of Dog is called for execution. can we create reference of bark method so that we can use then bark method can called/execute.

       We can create a method reference  dog::bark;   ( it will not execute, it is just a method reference)

        Runnable r =  dog::bark;
        here r is the reference of bark method,  (Why Runnable because Runnable having one run() method that is without argument and here argument matters not the return type)
        Here don't understand that we are creating thread or something else, here just using functional interface as Runnable best suite because having run() method i.e 0 argument and bark() method is 0 argument.
        bark() is without argument means need a functional interface(We can use existing or can create) from there we can refer and call.

       r.run();       //When we call this bark method will execute.

    Note : We can create our functional interface that will have only one method with 0 argument instead of existing Functional interface Runnable (Return type and access specifier does not matter)

  Other Example :

          Calculator cal = new Calculator();
                cal.sum(5,10);

        Here we need Functional interface that have only one method with 2 arguments (Either use existing or create new custom Functional Interface)

        Comparator<Integer> c : cal::sum;
         int result = c.compare(10,20)        ( no matters return type of access specifier, just should have functional interface method with 2 arguments)

 *
 *
 * Categories of Method Reference :
 *   1. static method =>    Class name :: method name
 *   2. instance method =>  Object reference :: method name
 *       In method reference the method argument must be same.
 *       It does not care about the return type and modifiers(same or not)
 *
 * Constructor Reference :  Class name :: new
 *      If the functional interface method return an object, We should go for constructor reference.
 *
 *
 *
 */

interface A
{
    int method(int a, int b);
}

class Dog
{
    void bark()
    {
        System.out.println("Bow Bow");
    }
}

class Calculator
{
    public int sum(int a, int b)
    {
        return a + b;
    }

    public int multy(int a, int b)
    {
        return a * b;
    }
}


public class Demo
{
   public static void main(String args[])
   {
       Dog d = new Dog();
       Runnable r =  d::bark;
        r.run();

       Calculator cal = new Calculator();
       Comparator<Integer> comp = cal :: sum;
       int result = comp.compare(10,20);
       System.out.println("Result => " + result);

       Calculator cal2 = new Calculator();
       A a =  cal2::sum;
       int result2 = a.method(100,200);
       System.out.println("Result => " + result2);

       Calculator cal3 = new Calculator();
       A a1 =  cal3::multy;
       int result3 = a1.method(100,200);
       System.out.println("Result => " + result3);

   }
}
