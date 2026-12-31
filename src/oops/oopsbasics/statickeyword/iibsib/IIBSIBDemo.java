package oops.oopsbasics.statickeyword.iibsib;

class Demo
{
    {
        System.out.println("I am instance init block");
    }

    {
        System.out.println("I am second instance init block");
    }

    static
    {
        System.out.println("I am static block");
    }

    static
    {
        System.out.println("I am second static block");
    }

    Demo()
    {
        System.out.println("I am constructor");
    }

    Demo(int x )
    {
        System.out.println("I am constructor => " + x);
    }
}

public class IIBSIBDemo
{
    public static void main(String args[])
    {
        Demo obj = new Demo();
        Demo obj2 = new Demo(101);
    }

}


// Output :

//        I am static block
//        I am second static block
//        I am instance init block
//        I am second instance init block
//        I am constructor

//        I am instance init block
//        I am second instance init block
//        I am constructor => 101