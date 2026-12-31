package oops.accessspecifier.secondpack;

import oops.accessspecifier.onepack.ProtectedDemo;

/*
     // A protected member is accessible in another package only through inheritance, not through an instance of the superclass.

        public class CallProtected extends ProtectedDemo
        {
            public static void  main(String args[])
            {
                // We can not call protected member(variable and method) by creating of by their class object.
                System.out.println(new ProtectedDemo().amount);
                new ProtectedDemo().m1(); // not possible

                // yes if members are static then you can call from under main method because under main method you can call static things.
                System.out.println(ProtectedDemo.amount);
                  ProtectedDemo.m1();
            }
        }

 */


class Test extends ProtectedDemo
{
    void callProtectedData()
    {
        m1();
        System.out.println(amount);
        System.out.println(this.amount);
        System.out.println(super.amount);
    }
}

public class CallProtected
{
    public static void  main(String args[])
    {
        Test t = new Test();
        t.callProtectedData();

    }

}
