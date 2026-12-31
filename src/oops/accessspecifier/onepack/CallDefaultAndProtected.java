package oops.accessspecifier.onepack;

public class CallDefaultAndProtected
{
    public static void main(String args[])
    {
        //Calling default member from other class in same package
         DDemo d = new DDemo();
           d.display();
           System.out.println(d.name);

         ProtectedDemo pd = new ProtectedDemo();
            pd.m1();
            System.out.println(pd.amount);
    }
}
