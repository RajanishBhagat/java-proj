package oops.polymorphism.superkeyword;

/**
 * super is a keyword in java used to refer to the immediate parent class object.
 * It is mainly used when:
 *      - Parent and child class have same variable/method names
 *      - Calling parent class constructor
 *
 * Uses of super (There are 3 main uses)
 *    - super keyword used to access parent class variable
 *    - super() to call parent class constructor. (java by default will automatically add in first line of constructor)
 *    - super.method() to call parent class method
 *
 * Note : Difference between this and super.
 *  -  this keyword works for current class object
 *  -  super works for immediate parent class object
 *
 */

class Animal
{
    String name = "Animal";
}

class Dog extends Animal
{
    String name = "Dog";

    void display()
    {
        System.out.println(name);
        System.out.println(super.name);
    }
}
public class SuperKeyword
{
   public static void main(String args[])
   {
       Dog obj = new Dog();
         obj.display();
   }
}
