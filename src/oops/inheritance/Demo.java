package oops.inheritance;

/**
 * Inheritance is an OOP feature in Java where one class acquires the properties (variables) and behaviors (methods) of another class.
 * It allows code reusability and creates a parent-child relationship between classes.
 * In Java:
 *         Parent class → Superclass / Base class
 *         Child class → Subclass / Derived class
 *
 * Syntax :
 *.           class Parent
 *            {
 *                 // variables and methods
 *            }
 *            class Child extends Parent
 *            {
 *                 // child can use parent members
 *            }
 *
 */


class A
{
    String name = "Dog";
    void eat()
    {
        System.out.println("Animal is eating");
    }
    void bark() {
        System.out.println("Dog is barking");
    }
}


class B extends A
{
    void bark() {
        System.out.println(name);
        System.out.println("Dog is barking");
        System.out.println("Stop, Dog will not bark");
    }
}


public class Demo
{
    public static void main(String[] args)
    {
        B dog = new B();
        dog.eat();   // Parent method
        dog.bark();    // Child method
        System.out.println(dog.name);

    }
}


/** Here :
 *  Animal  (Parent)
 *    |
 *    |
 *   Dog   (Child)
 *
 *   Dog inherits:
 *    name
 *    eat()
 *   from Animal
 *
 *
 */