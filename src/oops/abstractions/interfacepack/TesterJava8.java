package oops.abstractions.interfacepack;


interface MyInter
{
    public static final int fees = 5000;
    public abstract void disp();

    public static void show()   //
    {
        System.out.println("static method interface introduced from jdk 1.8");
        System.out.println("Static methods in interfaces used to define utility methods with implementation");
        System.out.println("they are called using the interface name, not through implementing classes");
        System.out.println("interface static methods can be only accessible by Interface, not by their child class.");
    }

    public default void display()
    {
        System.out.println("default method, if something want to add in interface and donot want to disturb to child class class to implement this.");
        System.out.println("and you can call it by only implementation(child class) object who implements this interface");
        System.out.println("Suppose 100 class implements interface and you want to add something in interface and donot want to disturb all 100 class, you can use default method");
    }
}

public class TesterJava8 implements MyInter
{
    public void disp()
    {
        System.out.println("No I have the body");
    }

    public static void main(String args[])
    {
        TesterJava8 inter = new TesterJava8();
        System.out.println(MyInter.fees);
        System.out.println(TesterJava8.fees);

        inter.disp();
        MyInter.show();   // called static method of interface
        inter.display();  // default method of interface

    }
}
