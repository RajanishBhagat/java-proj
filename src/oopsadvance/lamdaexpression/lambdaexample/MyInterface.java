package oopsadvance.lamdaexpression.lambdaexample;

/**
 * Functional Interface : Interface contains only 1 abstract method known as functional interface.
 *  For example : Runnable, Comparable, Callable
 *  Like Runnable interface having only one method i.e run() and we are overriding it to use,so its kind of functional interface.
 *
 * Functional interface contains only 1 abstract method and to make sure for future it should not contain more than one abstract method,
 * use annotations @FunctionalInterface
 *
 * 
 * Means Java will not give compiler error, if you will keep more than one abstract method.
 *  
 * public interface MyInterface 
 *  {
 *     public abstract void sayHello();
 *     public abstract void sayBye();
 *  }
 * 
 * But if you use annotation @FunctionalInterface,  will give compiler error "Multiple non-overriding abstract methods found in interface" means keep only one abstract method because , you used @FunctionalInterface interface.
 *
 * Why we need functional interface : To call lambda we require functional interface.
 */

/**
 * Interface having exactly single abstract method(SAM)  but can have any number of default and static methods.
 *
         @FunctionalInterface
         public interface MyInterface
         {
                 public abstract void sayHello();  // abstract method

                 default void sayBye()
                 {
                 System.out.println("Bye Bye......");  // default methods
                 }

                 public static void sayOk()
                 {
                 System.out.println("Okay......."); // static methods
                 }
         }
 */


@FunctionalInterface
public interface MyInterface 
{
    public abstract void sayHello();  // abstract method

    default void sayBye()
    {
        System.out.println("Bye Bye......");  // default methods
    }

    public static void sayOk()
    {
        System.out.println("Okay......."); // static methods
    }
}


/**
 * What are the different way to use this interface..
 *  1. create sepearate class (like we Created InterfaceImplement)  and implements the interface
 *  2. or, anonymous class for implementing interface
 *  3. or, lambda expression
 *
 */


