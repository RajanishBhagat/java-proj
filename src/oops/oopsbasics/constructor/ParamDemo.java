package oops.oopsbasics.constructor;

public class ParamDemo
{
    String name;
    int age;
    ParamDemo(String name,int age)
    {
        this.name = name;
        this.age = age;
    }

    void display()
    {
        System.out.println("I am the method");
        System.out.println("Name is = " + name);
        System.out.println("Age is = " + age);
    }

    public static void main(String args[])
    {
        ParamDemo demo = new ParamDemo("Raj",30);
        demo.display();
    }

}
