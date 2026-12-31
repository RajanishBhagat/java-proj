package oops.oopsbasics.classmethodvariables;

public class MethodParam
{
    String name;
    int age;

    void data(String name, int age)
    {
        this.name = name;
        this.age = age;
    }

    void display()
    {
        System.out.println(name);
        System.out.println(age);
    }

    public static void main(String args[]) {
        MethodParam demo = new MethodParam();
        demo.data("Raj",35);
        demo.display();
    }
}
