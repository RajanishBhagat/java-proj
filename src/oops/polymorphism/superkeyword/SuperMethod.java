package oops.polymorphism.superkeyword;

class A {


    void sound() {

        System.out.println("Parent class code");

    }

}

class B extends A
{
    void sound() {

        super.sound();
        System.out.println("Child class code");

    }
}

public class SuperMethod
{
    public static void main(String args[])
    {
        B obj = new B();
          obj.sound();
    }
}
