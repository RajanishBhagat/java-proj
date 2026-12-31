package oops.oopsbasics.classmethodvariables;

public class MethodObjectDemo
{
    void mensWear()
    {
        System.out.println("Mens Wear");
    }

    void womenWear()
    {
        System.out.println("Women Wear");
    }

    void eGadget()
    {
        System.out.println("E Gadget");
    }

    public static void main(String args[])
    {
        // with the help of new keyword, creating an object

        MethodObjectDemo obj  = new MethodObjectDemo();
           obj.mensWear();
           obj.womenWear();
           obj.eGadget();
    }
}
