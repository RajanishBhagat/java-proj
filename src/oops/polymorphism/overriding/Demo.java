package oops.polymorphism.overriding;

class Animal {


    void sound() {

        System.out.println("Animal sound");

    }

}

class Dog extends Animal {

    @Override
    void sound() {

        System.out.println("Dog barking");

    }

}

public class Demo
{
    public static void main(String[] args) {


        Animal animal = new Dog();

        animal.sound();

    }
}

// At runtime, Java decides to call the Dog implementation.