package oops.polymorphism.superkeyword;

class X {

    void getName(String name) {
        System.out.println("Name is = " + name);
    }

}

class Y extends X
{
    void getName() {

        super.getName("Raj");
        System.out.println("Child class code");
    }

    void otherMethod() {

        System.out.println("****************************");
        super.getName("Raj K B");
        System.out.println("Child class code");
    }
}

public class SuperMethodParam
{
    public static void main(String args[])
    {
       Y obj = new Y();
         obj.getName();
         obj.otherMethod();
    }
}
