package oops.abstractions.interfacepack;

interface Inter
{
    public static final int fees = 5000;
    public abstract void disp();
}
public class Tester implements Inter
{
    public void disp()
    {
        System.out.println("No I have the body");
    }

    public static void main(String args[])
    {
        Inter inter = new Tester();
           inter.disp();

        System.out.println(Inter.fees);
        System.out.println(Tester.fees);
    }
}
