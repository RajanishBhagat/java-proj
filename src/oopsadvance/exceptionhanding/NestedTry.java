package oopsadvance.exceptionhanding;

public class NestedTry
{
    public static void main(String args [])
    {
        try
        {
             int a = Integer.parseInt(args[0]);
             int b = Integer.parseInt(args[1]);
             int result = 0;

             try
             {
                result = a/b;
                 System.out.println(result);
             }
             catch (ArithmeticException e)
             {
                 System.out.println(e);
             }
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }
}
