package oops.polymorphism.overloading;

/**
 * Polymorphism : Polymorphism means "one thing having many forms".
 * Polymorphism is an OOP concept where the same method or object can perform different behaviors.
 * It is mainly used to achieve flexibility and reusability in code.
 * There are two types of polymorphism in Java:
 *      1. Compile-time Polymorphism (Method Overloading)
 *          When We have more than one method with same name, but different parameters with in a class.
 *
 *      2. Runtime Polymorphism (Method Overriding)
 *          When We have same method(method name and parameters should be same) in parent class as well as in child class.
 *
 */

class Calculator
{
    int add(int a, int b) {

        return a + b;

    }


    int add(int a, int b, int c) {

        return a + b + c;

    }
}
public class Demo
{
    public static void main(String[] args) {


        Calculator cal = new Calculator();


        System.out.println(cal.add(10,20));

        System.out.println(cal.add(10,20,30));

    }
}

// The compiler decides which method to call.