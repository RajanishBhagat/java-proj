package oops.polymorphism.instanceofoperator;

/**
 * The instanceof operator is also used to check whether an object of a class is also an instance of the interface implemented by the class.
 *
 * class which  implements interface or class which extends class, only will be checked for instanceOf
 *
 */


interface Animal {
}

class Dog implements Animal {
}

public class InstanceOfInterfaceDemo
{
    public static void main(String[] args) {

        // create an object of the Dog class
        Dog d1 = new Dog();

        // checks if the object of Dog
        // is also an instance of Animal
        System.out.println(d1 instanceof Animal);  // returns true

   //     System.out.println(new InstanceOfInterfaceDemo() instanceof Dog); // will give error because InstanceOfInterfaceDemo not extending in implementing

    }
}
