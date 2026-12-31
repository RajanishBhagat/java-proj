package oops.abstractions.abstractpack;

/**
 * Abstraction means hide the complexity and show the functionality (To achieve security - hide certain details and only show the important details of an object.)
 * Abstraction can be achieved with either abstract classes or interfaces.
 * Abstract Class :
 * An abstract class can have both abstract and regular methods(concrete methods):
 *
 * abstract keyword can be used before the class and methods, but we can not use before the variables.
 * Abstract class : abstract class contains the partial implementation of the method, it means abstract class can have both type of methods.
 *   1. Method with body.   (concrete method)
 *   2. Method without body (abstract method)
 * Abstract Method : abstract method are those method those are not having the body. they are always followed by semicolon(;)
 *
 *   - We cannot create an object of the abstract class because it is incomplete, we can only inherit the abstract class.
 *   - We can have constructor in the abstract class because of the constructor chaining.
 *   - If one abstract class inherit the other abstract class then no need to override the superclass abstract method.
 *
 * Q. How can you force your programmer to implement only the features of your class ?
 * - By writing an abstract class or an interface.
 *
 * Q. Can you declare a class as abstract final also ?
 * - No, abstract class needs a subclass.
 *
 * Abstract Method : abstract method are those method those are not having the body. they are always followed by semicolon(;)
 *
 * Note : Child class has to override the all abstract method of the abstract class. Otherwise, it would give the error.
 *
 * Why need abstract and interface ?
 *   It contains the abstract method i.e without body and their implementations is done by third party vendors only provide a specification of method prototype.
 *
 * Important facts:
 *  1. It is optional to have the abstract method in the abstract class.
 *       abstract class LegalClass
 *       {
 *           public void disp()
 *           {
 *
 *           }
 *       }
 *
 *  2. Abstract method can only be written inside the abstract class.
 *
 *      class IllegalClas
 *       {
 *           public abstract void disp().   // It will give the compile time error
 *       }
 *
 */


abstract class Animal
{
    public abstract void animalSound();   // abstracte method

    public void disp() {                     // Concrete method
        System.out.println("Concrete Method");
    }
}

class Dog extends Animal {
    public void animalSound()
    {
        // The body of animalSound() is provided here
        System.out.println("The dog says: bhoo bhoo");
    }
}

public class Main
{
     public static void main(String args[])
     {
        // Animal animal = new Dog();
         Dog d = new Dog();
            d.animalSound();
            d.disp();
     }
}
