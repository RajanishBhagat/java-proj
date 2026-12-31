package oops.oopsbasics.classmethodvariables;

public class SameInstanceLocalVar
{
    int num = 100;

    void printMe()
    {
        int num = 200;
        System.out.println(num);
        System.out.println(this.num);
    }

    public static void main(String args[])
    {
        SameInstanceLocalVar var = new SameInstanceLocalVar();
           var.printMe();
    }
}
