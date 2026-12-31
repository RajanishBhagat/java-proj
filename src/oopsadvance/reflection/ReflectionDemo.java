package oopsadvance.reflection;

import java.lang.reflect.Modifier;

/**
 * Reflection in Java is a feature that allows a program to inspect and manipulate its own classes, methods, fields,
 * constructors, and objects at runtime, even if their details were not known at compile time.
 *
 *
 */
class Animal
{
}

// put this class in different Dog.java file
class Dog extends Animal
{
    public void display() {
        System.out.println("I am a dog.");
    }
}

public class ReflectionDemo
{
    public static void main(String args[])
    {
        Dog d1 = new Dog();
        Class className = d1.getClass(); //  using getClass()
        System.out.println("Name: " +className.getName()); // get name of the class

        System.out.println("Superclass: " + className.getSuperclass().getName());

//        int modifier = className.getModifiers();
//        String mod = Modifier.toString(modifier);
//        System.out.println("Modifier: " + mod);


    }

}
