package oops.inheritance;

/**
 * We can use the instanceof operator to check if objects of the subclass is also an instance of the superclass.
 *
 */

// superclass
class Animal {
}

// subclass
class Dog extends Animal {
}

public class InstanceOfInhertDemo extends Dog
{
    public static void main(String[] args) {

        // create an object of the subclass
        InstanceOfInhertDemo d1 = new InstanceOfInhertDemo();

        // checks id d1 is an instance of the class InstanceOfInhertDemo
        System.out.println(d1 instanceof InstanceOfInhertDemo);

        // checks if d1 is an instance of the subclass
        System.out.println(d1 instanceof Dog);        // prints true

        // checks if d1 is an instance of the superclass
        System.out.println(d1 instanceof Animal);     // prints true
    }
}
