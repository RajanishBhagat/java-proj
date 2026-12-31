package oops.oopsbasics.classmethodvariables;

public class MethodVariablesDemo
{
    String name;
    int age;

    void data()
    {
        name = "Raj";
        age = 30;
    }

    void display()
    {
        System.out.println(name);
        System.out.println(age);
    }

    public static void main(String args[])
    {
        MethodVariablesDemo demo = new MethodVariablesDemo();
          demo.data();
          demo.display();

          //Update the value at runtime
          demo.name = "Munna";
          demo.age = 31;
          demo.display();

    }
}
