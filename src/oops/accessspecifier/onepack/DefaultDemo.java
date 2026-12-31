package oops.accessspecifier.onepack;

class DDemo
{
    String name = "default";
    void display()
    {
        System.out.println("Name is = " + name);
    }

}

public class DefaultDemo
{
    public static void main(String args[])
    {
        DDemo obj = new DDemo();
           obj.display();
    }
}
